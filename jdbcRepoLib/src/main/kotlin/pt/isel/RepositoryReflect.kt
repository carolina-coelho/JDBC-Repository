package pt.isel

import java.sql.Connection
import kotlin.reflect.KClass
import kotlin.reflect.cast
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

            // Obtém o primeiro construtor da classe
            val constructor = domainKlass.constructors.first()

            // Mapeia os valores do ResultSet para os parâmetros do construtor
            val args = constructor.parameters.map { param ->

                val paramName = param.name ?: error("Parameter name is null")
                param.type.javaClass
                val kclass = param.type.classifier as KClass<*>
                when(kclass.java.toString()){

                    "long" -> {
                        val value = rs.getLong(paramName)
                        if (rs.wasNull()) null else value
                    }
                    "int" -> {
                        val value = rs.getInt(paramName)
                        if (rs.wasNull()) null else value
                    }
                    "string" -> rs.getString(paramName)

                    "java.sql.Date" -> rs.getDate(paramName)

                    else -> rs.getObject(paramName)

                }

            }

            // Cria a instância de T usando o construtor
            return constructor.call(*args.toTypedArray())
        }
    }

    override fun getAll(): List<T> {
        val query = "SELECT * FROM $tableName "

        connection.prepareStatement(query).use { stmt ->
            stmt.executeQuery().use { rs ->
                val list = mutableListOf<T>()

                val constructor = domainKlass.primaryConstructor!!

                while (rs.next()) {
                    val args = constructor.parameters.map { param ->
                        println("param.name ${param.name}")

                        val paramName = param.name ?: error("Parameter name is null")

                        param.type.javaClass
                        val kclass = param.type.classifier as KClass<*>
                        when(kclass.java.toString()){

                            "long" -> {
                                val value = rs.getLong(paramName)
                                if (rs.wasNull()) null else value
                            }
                            "int" -> {
                                val value = rs.getInt(paramName)
                                if (rs.wasNull()) null else value
                            }
                            "string" -> rs.getString(paramName)

                            "java.sql.Date" -> rs.getDate(paramName)

                            else -> rs.getObject(paramName)

                        }

                    }
                    list.add(constructor.call(*args.toTypedArray()))///////NAO USAR ADD!!!!!!!!!!!

                }
                return list
            }
        }
    }

    //entity- objeto atualizado certo??????
    override fun update(entity: T) {
        val setClause = properties.joinToString { "$it = ?" } //para cada campo substitui por "campo = ?"
        val query = "UPDATE $tableName SET $setClause WHERE $idField = ?" //cria a query
        connection.prepareStatement(query).use { stmt ->
            properties.forEachIndexed { index, prop ->
                stmt.setObject(index + 1, domainKlass.memberProperties.find { it.name == prop }?.getter?.call(entity)) //para cada parametro do objeto vai fazer um call para colocar na query
            }
            // Aqui vais buscar o valor real do campo 'id' no objeto entity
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