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
}
