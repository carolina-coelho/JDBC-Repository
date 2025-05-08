import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory
import pt.isel.FakeConnection
import pt.isel.Repository
import pt.isel.RepositoryDynamic
import pt.isel.RepositoryReflect
import pt.isel.chat.*
import java.sql.Date
import java.util.stream.Stream
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class RepositoryTest {

    companion object {
        @JvmStatic
        fun repositoryProvider(): Stream<Triple<String, Repository<*, *>, Any>> {
            val channel = Channel(
                name = "General",
                type = ChannelType.PUBLIC,
                createdAt = 1707720000L,
                isArchived = false,
                maxMessageLength = 500,
                maxMembers = 100,
                isReadOnly = false,
                lastMessageTimestamp = 1707722600L
            )

            val user = User(
                id = 1L,
                name = "Ana",
                email = "ana@example.com",
                birthdate = Date.valueOf("2000-01-01")
            )

            val message = Message(
                id = 1L,
                content = "Hello World!",
                timestamp = 123456789L,
                user = user,
                channel = channel
            )

            return Stream.of(
                Triple("reflective", RepositoryReflect<String,Channel>(FakeConnection(), Channel::class), channel),
                Triple("dynamic", RepositoryDynamic<String,Message>(FakeConnection(), Message::class), message)
            )
        }
    }

    @TestFactory
    fun testRepositories(): Stream<DynamicTest> {
        return repositoryProvider().map { (name, rawRepo, entity) ->
            DynamicTest.dynamicTest("Testing $name repository with ${entity::class.simpleName}") {
                @Suppress("UNCHECKED_CAST")
                val repo = rawRepo as Repository<Any, Any>
                val id = when (entity) {
                    is Channel -> entity.name
                    is Message -> entity.id
                    else -> error("Unsupported entity type")
                } as Any

                repo.update(entity)
                val result = repo.getById(id)
                assertNotNull(result)
                assertEquals(entity, result)
            }
        }
    }
}