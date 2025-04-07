import org.junit.jupiter.api.Assertions.*
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.Show
import java.sql.Connection
import java.sql.Date
import java.sql.DriverManager
import kotlin.test.Test

class ShowRepositoryTest {
    private val connection: Connection = DriverManager.getConnection(DB_URL)
    private val repository: Repository<Long, Show> =
        RepositoryReflect(connection, Show::class)

    @Test
    fun `getAll should return all shows`() {
        val shows = repository.getAll()
        println("shows")
        assertEquals(4, shows.size)
    }

    @Test
    fun `getById should return correct show`() {
        val show = repository.getById(1)
        assertNotNull(show)
        assertEquals("Lago dos Cisnes", show?.title)
        assertEquals(120, show?.duration)
    }


    @Test
    fun `delete should remove a show`() {
        val show = repository.getById(1)
        repository.deleteById(show?.id ?: return)
        val shows = repository.getAll()
        assertEquals(3, shows.size)
    }

}
