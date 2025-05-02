package pt.isel.specificrepos

import pt.isel.RepositoryReflect
import pt.isel.chat.User
import java.sql.Connection

class RepositoryUser(connection: Connection) : RepositoryReflect<Long,User>(connection, User::class) {
}