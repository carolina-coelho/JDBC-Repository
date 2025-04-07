import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.Dancer
import java.sql.Connection
import java.sql.DriverManager
import kotlin.test.Test


class DancerRepositoryTest {
    private val connection: Connection = DriverManager.getConnection(DB_URL)
    private val repository: Repository<Long, Dancer> =
        RepositoryReflect(connection, Dancer::class)

    @Test
    fun `getAll should return all dancers`() {
        val schools = repository.getAll()
        assertEquals(6, schools.size)
        println("dancers")
    }





}
