package pt.isel

import java.sql.Connection
import kotlin.reflect.KClass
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
    private val idField = properties.filter { it == "id" }.first()


    override fun getById(id: K): T? {
        if (idField.isEmpty()) return null
        val query = "SELECT * FROM $tableName WHERE $idField = ?"

        connection.prepareStatement(query).use { stmt ->
            stmt.setObject(1, id)

            val rs = stmt.executeQuery()
            if (!rs.next()) return null

            val constructor = domainKlass.constructors.first()

            val args = constructor.parameters.map { param ->
                val paramName = param.name ?: error("Parameter name is null")

                // Obtem a propriedade correspondente
                val prop = domainKlass.memberProperties.find { it.name == paramName }
                    ?: error("No property found for parameter $paramName")

                // Verifica se tem @Column
                val columnAnnotation = prop.annotations.filterIsInstance<Column>().firstOrNull()
                val columnName = columnAnnotation?.name ?: paramName

                val kclass = param.type.classifier as KClass<*>

                // Se for uma entidade (tem @Table), então é FK
                if (kclass.annotations.any { it is Table }) {
                    // Lê valor da FK no resultset
                    val fkValue = rs.getObject(columnName)
                    // Cria repositório e chama getById
                    val repo = RepositoryReflect<Any, Any>(connection, kclass as KClass<Any>)
                    repo.getById(fkValue)
                } else {
                    // Tipos primitivos e simples
                    when (kclass) {
                        Long::class -> {
                            val value = rs.getLong(columnName)
                            if (rs.wasNull()) null else value
                        }
                        Int::class -> {
                            val value = rs.getInt(columnName)
                            if (rs.wasNull()) null else value
                        }
                        String::class -> rs.getString(columnName)
                        java.sql.Date::class -> rs.getDate(columnName)
                        else -> rs.getObject(columnName)
                    }
                }
            }

            return constructor.call(*args.toTypedArray())
        }
    }

    override fun getAll(): List<T> {
        val query = "SELECT * FROM $tableName"

        connection.prepareStatement(query).use { stmt ->
            stmt.executeQuery().use { rs ->
                val list = mutableListOf<T>()
                val constructor = domainKlass.primaryConstructor!!

                while (rs.next()) {
                    val args = constructor.parameters.map { param ->
                        val paramName = param.name ?: error("Parameter name is null")

                        val prop = domainKlass.memberProperties.find { it.name == paramName }
                            ?: error("No property found for parameter $paramName")

                        val columnName = prop.findAnnotation<Column>()?.name ?: prop.name

                        val kclass = param.type.classifier as KClass<*>

                        if (kclass.annotations.any { it is Table }) {
                            val fkColumnName = prop.findAnnotation<Column>()?.name
                                ?: error("Missing @Column annotation for foreign key field '${prop.name}'")

                            // Extrai a classe do tipo da PK da entidade referida
                            val pkClass = kclass.memberProperties
                                .find { it.annotations.any { it is Pk } }
                                ?.returnType
                                ?.classifier as? KClass<*>
                                ?: error("No @Pk property found in ${kclass.simpleName}")

                            val fkValue = when (pkClass) {
                                Long::class -> rs.getLong(columnName).takeIf { !rs.wasNull() }
                                Int::class -> rs.getInt(columnName).takeIf { !rs.wasNull() }
                                String::class -> rs.getString(columnName)
                                java.sql.Date::class -> rs.getDate(columnName)
                                else -> rs.getObject(columnName)
                            }

                            if (fkValue == null) null
                            else {
                                val repo = RepositoryReflect<Any, Any>(connection, kclass as KClass<Any>)
                                repo.getById(fkValue)
                            }
                        } else {
                            when (kclass) {
                                Long::class -> rs.getLong(columnName).takeIf { !rs.wasNull() }
                                Int::class -> rs.getInt(columnName).takeIf { !rs.wasNull() }
                                String::class -> rs.getString(columnName)
                                java.sql.Date::class -> rs.getDate(columnName)
                                else -> rs.getObject(columnName)
                            }
                        }
                    }

                    list += constructor.call(*args.toTypedArray())
                }

                return list
            }
        }
    }

    override fun update(entity: T) {
        val setClause = properties.joinToString { propName ->
            val prop = domainKlass.memberProperties.find { it.name == propName }!!
            val isEntity = prop.returnType.classifier is KClass<*> &&
                    (prop.returnType.classifier as KClass<*>).annotations.any { it is Table }
            if (isEntity) {
                val column = prop.annotations.filterIsInstance<Column>().firstOrNull()
                    ?: error("Entity property '$propName' needs a @Column annotation")
                "${column.name} = ?"
            } else {
                "$propName = ?"
            }
        }

        val query = "UPDATE $tableName SET $setClause WHERE $idField = ?"

        connection.prepareStatement(query).use { stmt ->
            properties.forEachIndexed { index, propName ->
                val prop = domainKlass.memberProperties.find { it.name == propName }!!
                val value = prop.getter.call(entity)
                val kclass = prop.returnType.classifier as? KClass<*>

                val toSet = if (kclass != null && kclass.annotations.any { it is Table }) {
                    // Campo é uma entidade -> extrai o valor da PK
                    val pkProp = kclass.memberProperties.find { it.annotations.any { it is Pk } }
                        ?: error("No @Pk found in ${kclass.simpleName}")
                    pkProp.getter.call(value)
                } else {
                    value
                }

                stmt.setObject(index + 1, toSet)
            }

            val idValue = domainKlass.memberProperties.find { it.name == idField }?.getter?.call(entity)
            stmt.setObject(properties.size + 1, idValue)
            stmt.executeUpdate()
        }
    }

    override fun deleteById(id: K) {
        val query = "DELETE FROM $tableName WHERE $idField = ?"
        connection.prepareStatement(query).use { stmt ->
            stmt.setObject(1, id)
            stmt.executeUpdate()
        }
    }
}