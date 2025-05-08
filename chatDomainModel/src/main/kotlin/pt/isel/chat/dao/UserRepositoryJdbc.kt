package pt.isel.chat.dao

import pt.isel.Repository
import pt.isel.RepositoryDynamic
import pt.isel.RepositoryReflect
import pt.isel.chat.User
import java.sql.Connection
import java.sql.ResultSet

class UserRepositoryJdbc(
    connection: Connection
): RepositoryReflect<Long, User>(connection, User::class.java) {

    override fun mapRowToEntity(rs: ResultSet): User {
        return User(
            id = rs.getLong(1),  // O ID do usuário, geralmente é a primeira coluna
            name = rs.getString("name"),  // Nome do usuário
            email = rs.getString("email"),  // Email do usuário
            birthdate = rs.getDate("birthdate")  // Data de nascimento
        )
    }

}
