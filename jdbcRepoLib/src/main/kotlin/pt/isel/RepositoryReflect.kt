package pt.isel

import java.sql.Connection
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

class RepositoryReflect<K : Any, T : Any>(
    private val connection: Connection,
    private val domainKlass: KClass<T>,
) : Repository<K, T> {

    private val tableName = domainKlass.simpleName?.lowercase()
    private val idField = domainKlass.memberProperties.first { it.findAnnotation<Pk>() != null }


    override fun getById(id: K): T? {
        val query = "SELECT * FROM $tableName WHERE ${idField.name} = ?"

        connection.prepareStatement(query).use { stmt ->
            stmt.setObject(1, id)

            val rs = stmt.executeQuery()
            if (!rs.next()) return null

            val constructor = domainKlass.primaryConstructor ?: throw IllegalArgumentException("No constructor")
            val map = mutableMapOf<KParameter, Any?>()
            constructor.parameters.forEach { param ->
                val paramName = param.findAnnotation<Column>()?.name ?: param.name

                val kclass = param.type.classifier as KClass<*>

                val value = when (kclass) {
                    Long::class -> rs.getLong(paramName).takeIf { !rs.wasNull() }
                    Boolean::class -> rs.getBoolean(paramName).takeIf { !rs.wasNull() }
                    Int::class -> rs.getInt(paramName).takeIf { !rs.wasNull() }
                    String::class -> rs.getString(paramName)
                    java.sql.Date::class -> rs.getDate(paramName)
                    else -> if (kclass.java.isEnum) {
                        val enumName = rs.getString(paramName)
                        enumName?.let {
                            java.lang.Enum.valueOf(kclass.java as Class<out Enum<*>>, it)
                        }
                    } else {
                        val fkValue = rs.getObject(paramName)
                        val repo =
                            RepositoryReflect<Any, Any>(connection, kclass as KClass<Any>) //criamos um novo repositório
                        repo.getById(fkValue)

                    }//outras tabelas

                }

                map[param] = value


            }

            return constructor.callBy(map)
        }
    }

    override fun getAll(): List<T> {
        val query = "SELECT * FROM $tableName"

        connection.prepareStatement(query).use { stmt ->
            stmt.executeQuery().use { rs ->
                val list = mutableListOf<T>()
                val constructor = domainKlass.primaryConstructor ?: throw IllegalArgumentException("No constructor")

                while (rs.next()) {
                    val map = mutableMapOf<KParameter, Any?>()

                    constructor.parameters.forEach { param ->
                        val paramName = param.findAnnotation<Column>()?.name ?: param.name
                        ?: error("Parameter name is null")

                        val kclass = param.type.classifier as KClass<*>

                        val value = when (kclass) {
                            Long::class -> rs.getLong(paramName).takeIf { !rs.wasNull() }
                            Boolean::class -> rs.getBoolean(paramName).takeIf { !rs.wasNull() }
                            Int::class -> rs.getInt(paramName).takeIf { !rs.wasNull() }
                            String::class -> rs.getString(paramName)
                            java.sql.Date::class -> rs.getDate(paramName)
                            else -> if (kclass.java.isEnum) {
                                val enumName = rs.getString(paramName)
                                enumName?.let {
                                    java.lang.Enum.valueOf(kclass.java as Class<out Enum<*>>, it)
                                }
                            } else {
                                val fkValue = rs.getObject(paramName)
                                val repo = RepositoryReflect<Any, Any>(
                                    connection,
                                    kclass as KClass<Any>
                                ) //criamos um novo repositório
                                repo.getById(fkValue)
                            }

                        }
                        map[param] = value
                    }

                    /*fun mapRowToEntety(rs: ResultSet): Any{
		val constructor= constructor.parameters.forEach { param ->
                        val paramName = param.findAnnotation<Column>()?.name ?: param.name
                        ?: error("Parameter name is null")

                        val kclass = param.type.classifier as KClass<*>

                        val value = when (kclass) {
                            Long::class -> rs.getLong(paramName).takeIf { !rs.wasNull() }
                            Boolean::class -> rs.getBoolean(paramName).takeIf { !rs.wasNull() }
                            Int::class -> rs.getInt(paramName).takeIf { !rs.wasNull() }
                            String::class -> rs.getString(paramName)
                            java.sql.Date::class -> rs.getDate(paramName)
                            else -> if (kclass.java.isEnum) {
                                val enumName = rs.getString(paramName)
                                enumName?.let {
                                    java.lang.Enum.valueOf(kclass.java as Class<out Enum<*>>, it)
                                }
                            } else {
                                val fkValue = rs.getObject(paramName)
                                val repo = RepositoryReflect<Any, Any>(
                                    connection,
                                    kclass as KClass<Any>
                                ) //criamos um novo repositório
                                repo.getById(fkValue)
                            }

                        }
                        map[param] = value
                    }

	}*/

                    list += constructor.callBy(map)
                }

                return list
            }
        }
    }


    override fun update(entity: T) {
        val allprop = domainKlass.memberProperties.filter { it.findAnnotation<Pk>() == null }

        val setClause = allprop.joinToString { prop ->
            val param = domainKlass.primaryConstructor?.parameters?.find { it.name == prop.name }
                ?: throw IllegalArgumentException("No constructor parameter for property '${prop.name}'")
            val columnName = param.findAnnotation<Column>()?.name ?: param.name
            "$columnName = ?"
        }

        val query = "UPDATE $tableName SET $setClause WHERE ${idField.name} = ?"

        connection.prepareStatement(query).use { stmt ->
            allprop.forEachIndexed { index, prop ->
                val rawValue = prop.getter.call(entity)

                val valueToSet = when {
                    rawValue == null -> null

                    rawValue::class.java.isEnum -> (rawValue as Enum<*>).name

                    isPrimitiveOrBasicType(rawValue) -> rawValue // 👈 agora isto está certo

                    else -> {
                        val kclass = rawValue::class
                        val repo = RepositoryReflect<Any, Any>(connection, kclass as KClass<Any>)
                        repo.update(rawValue)

                        val pkProp = kclass.memberProperties.find { it.findAnnotation<Pk>() != null }
                            ?: error("No @Pk found in ${kclass.simpleName}")
                        pkProp.getter.call(rawValue)
                    }
                }


                if (rawValue != null && rawValue::class.java.isEnum) {
                    stmt.setObject(index + 1, valueToSet, java.sql.Types.OTHER)
                } else {
                    stmt.setObject(index + 1, valueToSet)
                }
            }

            val idValue = idField.getter.call(entity)
            stmt.setObject(allprop.size + 1, idValue)
            stmt.executeUpdate()
        }
    }


    override fun deleteById(id: K) {
        val query = "DELETE FROM $tableName WHERE ${idField.name} = ?"
        connection.prepareStatement(query).use { stmt ->
            stmt.setObject(1, id)
            stmt.executeUpdate()
        }
    }

    private fun isPrimitiveOrBasicType(value: Any?): Boolean {
        return when (value) {
            is String, is Number, is Boolean, is java.sql.Date -> true
            else -> false
        }
    }

}