package pt.isel

import java.sql.Connection
import kotlin.reflect.KClass
import kotlin.reflect.full.memberProperties

class RepositoryReflect<K : Any, T : Any>(
    private val connection: Connection,
    private val domainKlass: KClass<T>,
) : Repository<K, T> {

    private val tableName = domainKlass.simpleName ?: error("Class must have a name")
    private val properties = domainKlass.memberProperties.map { it.name }
    private val idField = properties.filter { it == "id" }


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
                rs.getObject(param.name, param.type.javaClass)
            }

            // Cria a instância de T usando o construtor
            return constructor.call(*args.toTypedArray())
        }
    }

    override fun getAll(): List<T> {
        TODO("Not yet implemented")
    }

    override fun update(entity: T) {
        TODO("Not yet implemented")
    }

    override fun deleteById(id: K) {
        TODO("Not yet implemented")
    }
}
