import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.BalletSchool
import java.sql.Connection
import java.sql.DriverManager
import kotlin.test.Ignore
import kotlin.test.Test

@Ignore
class BalletSchoolRepositoryTest {
    private val connection: Connection = DriverManager.getConnection(DB_URL)
    private val repository: Repository<Long, BalletSchool> =
        RepositoryReflect(connection, BalletSchool::class)

    @Test
    fun `getAll should return 2 ballet schools`() {
        val schools = repository.getAll()
        assertEquals(2, schools.size)
    }

    @Test
    fun `can retrieve BalletSchool with dancers and shows`() {
        val school = repository.getById(1L)
        assertEquals("Academia de Coimbra", school?.name)
        assertTrue(school?.dancers!!.isNotEmpty())
        assertTrue(school.shows.isNotEmpty())
    }

    @Test
    fun `Escola Nacional de Dança should have correct location and 3 dancers`() {
        val school = repository.getById(1L)!! // A escola "Escola Nacional de Dança" tem o ID 1
        assertEquals("Lisboa", school.location)
        assertEquals(3, school.dancers.size)
    }




}
