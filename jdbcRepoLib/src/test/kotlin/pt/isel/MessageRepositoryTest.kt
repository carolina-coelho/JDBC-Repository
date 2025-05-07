package pt.isel

import pt.isel.chat.Message
import pt.isel.chat.dao.ChannelRepositoryJdbc
import java.sql.Connection
import java.sql.DriverManager
import java.sql.Statement.RETURN_GENERATED_KEYS
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNotSame

class MessageRepositoryTest {

    companion object {
        private val connection: Connection = DriverManager.getConnection(DB_URL)

        @JvmStatic
        fun repositories() =
            listOf<Repository<Long, Message>>(
                RepositoryDynamic(connection, Message::class),
                //loadDynamicRepo(connection, Message::class),
                //RepositoryReflect(connection, Message::class)
            )
    }

    @Test
    fun `getAll should return all messages`() {
        repositories().forEach { repository ->
            val messages: List<Message> = repository.getAll()
            assertEquals(20, messages.size)
        }
    }

    @Test
    fun `retrieve a message`() {
        repositories().forEach { repository ->
            val esportsMsg = repository.getAll().first { it.channel.name == "Esports Discussion" }
            val otherMsg = repository.getById(esportsMsg.id)
            assertNotNull(otherMsg)
            assertEquals(otherMsg, esportsMsg)
            assertNotSame(otherMsg, esportsMsg)
        }
    }

    @Test
    fun `retrieve message with PK three`() {
        repositories().forEach { repository ->
            val msg = repository.getById(3)
            assertNotNull(msg)
        }
    }

    @Test
    fun `update a message content`() {
        repositories().forEach { repository ->
            val devMsg = repository.getAll().first { it.channel.name == "Development" }
            val updatedMsg = devMsg.copy(content = "Only include relevant and reliable contents.")
            repository.update(updatedMsg)
            val retrieved = repository.getById(updatedMsg.id)
            assertNotNull(retrieved)
            assertEquals(updatedMsg, retrieved)
            assertNotSame(updatedMsg, retrieved)
        }
    }

    @Test
    fun `update a message channel`() {
        repositories().forEach { repository ->
            val devMsg = repository.getAll().first { it.channel.name == "Development" }
            val general = ChannelRepositoryJdbc(connection).getById("General")
            assertNotNull(general)
            val updatedMsg = devMsg.copy(channel = general)
            repository.update(updatedMsg)
            val retrieved = repository.getById(updatedMsg.id)
            assertNotNull(retrieved)
            assertEquals(updatedMsg, retrieved)
            assertNotSame(updatedMsg, retrieved)
        }
    }

    @Test
    fun `delete a message`() {
        repositories().forEach { repository ->
            val sql =
                """
                INSERT INTO messages (content, timestamp, user_id, channel_name)
                VALUES (?, ?, ?, ?)
                """
            val values =
                arrayOf<Any>(
                    "With Reflection we can provide an auto implementation of SQL operations via JDBC.",
                    LocalDate.now().toEpochDay(),
                    2,
                    "Development",
                )
            val pk =
                connection
                    .prepareStatement(sql, RETURN_GENERATED_KEYS)
                    .use { stmt ->
                        values.forEachIndexed { index, it -> stmt.setObject(index + 1, it) }
                        stmt.executeUpdate() // Executes the INSERT
                        stmt.generatedKeys.use { rs ->
                            rs.next()
                            rs.getLong(1)
                        }
                    }
            assertEquals(21, repository.getAll().size)
            repository.deleteById(pk)
            assertEquals(20, repository.getAll().size)
        }
    }
}
