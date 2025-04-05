package pt.isel

import java.sql.Connection
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.cast
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

class RepositoryReflect<K : Any, T : Any>(
    private val connection: Connection,
    private val domainKlass: KClass<T>,
) : Repository<K, T> {

    private val tableName = domainKlass.simpleName?.lowercase() + "s"
    private val properties = domainKlass.memberProperties.map { it.name }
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

                // Obtem a propriedade correspondente
                //val prop = domainKlass.memberProperties.find { it.name == paramName }
                // ?: error("No property found for parameter $paramName")

                // Verifica se tem @Column
                //val columnAnnotation = prop.annotations.filterIsInstance<Column>().firstOrNull()
                //val columnName = columnAnnotation?.name ?: paramName

                val kclass = param.type.classifier as KClass<*>

                // Se for uma entidade (tem @Table), então é FK
                //if (kclass.annotations.any { it is Table }) { //necessita-se para o message
                // Lê valor da FK no resultset
                //val fkValue = rs.getObject(columnName)
                // Cria repositório e chama getById
                //val repo = RepositoryReflect<Any, Any>(connection, kclass as KClass<Any>)
                //repo.getById(fkValue)

                // } else {
                // Tipos primitivos e simples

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
                    } else null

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
                            } else null

                        }
                        map[param] = value
                    }

                    list += constructor.callBy(map)
                }

                return list
            }
        }
    }


    override fun update(entity: T) {
        val allprop = domainKlass.memberProperties.filter { it.findAnnotation<Pk>() == null }
        val setClause = allprop.joinToString { prop ->
            val prop = domainKlass.memberProperties.find { it.name == prop.name }
                ?: throw IllegalArgumentException("No Property")
            val params = domainKlass.primaryConstructor?.parameters?.find { it.name == prop.name }
                ?: throw IllegalArgumentException("No Parameter")
            val anotation = params.findAnnotation<Column>()?.name ?: params.name
            "$anotation = ?"

        }
        println("setClause $setClause")

        val query = "UPDATE $tableName SET $setClause WHERE ${idField.name} = ?"

        connection.prepareStatement(query).use { stmt ->
            allprop.forEachIndexed { index, prop ->
                val rawValue = prop.getter.call(entity)

                val value = if (rawValue != null && rawValue::class.java.isEnum) {
                    (rawValue as Enum<*>).name
                } else {
                    rawValue
                }

                if (rawValue != null && rawValue::class.java.isEnum) {
                    stmt.setObject(index + 1, value, java.sql.Types.OTHER)
                } else {
                    stmt.setObject(index + 1, value)
                }
            }

            stmt.setObject(allprop.size + 1, idField.getter.call(entity))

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
}