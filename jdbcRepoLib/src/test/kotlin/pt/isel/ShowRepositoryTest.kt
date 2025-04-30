import org.junit.jupiter.api.Assertions.*
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.Show
import java.sql.Connection
import java.sql.Date
import java.sql.DriverManager
import kotlin.test.Test

// ------------------ correr de forma individual ------------------

class ShowRepositoryTest { // correr de forma individual
    private val connection: Connection = DriverManager.getConnection(DB_URL)
    private val repository: Repository<Long, Show> =
        RepositoryReflect(connection, Show::class)

    @Test
    fun `getAll should return all shows`() {
        val shows = repository.getAll()
        println("showssssssssssssssssssss $shows")
        assertEquals(4, shows.size)
    }

    @Test
    fun `getById should return correct show`() {
        val show = repository.getById(1)
        println("showwwwwwwwwwww $show")
        assertNotNull(show)
        assertEquals("Lago dos Cisnes", show?.title)
        assertEquals(120, show?.duration)
    }


    @Test
    fun `delete should remove a show`() {
        val show = repository.getById(2)
        repository.deleteById(show?.id ?: return)
        val shows = repository.getAll()
        assertEquals(3, shows.size)
    }

}
