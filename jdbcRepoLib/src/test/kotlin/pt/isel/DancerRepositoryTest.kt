import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.Dancer
import pt.isel.chat.dao.ChannelRepositoryJdbc
import java.sql.Connection
import java.sql.DriverManager
import kotlin.test.Test


class DancerRepositoryTest {
    private val connection: Connection = DriverManager.getConnection(DB_URL)
    private val repository: Repository<Long, Dancer> =
        RepositoryReflect(connection, Dancer::class)


    @Test
    fun `getAll should return all dancers`() {
        val dancers = repository.getAll()
        assertEquals(5, dancers.size)
    }

    @Test
    fun `getById should return correct dancer`() {
        val dancer = repository.getById(1)
        assertNotNull(dancer)
        assertEquals("Clara", dancer?.name)
    }

    @Test
    fun `delete should remove a dancer`() {
        val dancer = repository.getById(1)
        repository.deleteById(dancer?.id ?: return)
        val dancers = repository.getAll()
        assertEquals(4, dancers.size)
    }

    @Test
    fun `update should modify dancer`() {
        val dancer = repository.getById(1)
        val updatedDancer = dancer?.copy(role = "Lead Dancer", experienceYears = 6)
        repository.update(updatedDancer!!)
        val updated = repository.getById(1)
        assertEquals("Lead Dancer", updated?.role)
        assertEquals(6, updated?.experienceYears)
    }
}
