package pt.isel.chat.dao

import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.chat.Channel
import pt.isel.chat.Message
import pt.isel.chat.User
import pt.isel.loadDynamicRepo
import java.sql.Connection
import java.sql.ResultSet

class MessageRepositoryJdbc(
    connection: Connection
): RepositoryReflect<Long,Message>(connection, Message::class.java) {

    override fun mapRowToEntity (rs: ResultSet): Message{
        val userRepo: Repository<Long, User> = loadDynamicRepo(connection,User::class)
        val channelRepo: Repository<String, Channel> = loadDynamicRepo(connection,Channel::class)

        return Message(
            id = rs.getLong(1),
            content= rs.getString("content"),
            timestamp= rs.getLong("timestamp"),
            user= userRepo.getById(rs.getLong("user_id"))!!,
            channel= channelRepo.getById(rs.getString("channel_id"))!!,
        )

    }

}
