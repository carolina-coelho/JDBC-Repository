package pt.isel

import org.junit.jupiter.api.Assertions.*
import pt.isel.DB_URL
import pt.isel.Repository
import pt.isel.RepositoryReflect
import pt.isel.ballet.BalletSchool
import java.sql.Connection
import java.sql.DriverManager
import kotlin.test.Test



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
    fun `getById should return correct ballet school`() {
        val school = repository.getById(1)
        assertEquals("Escola Nacional de Dança", school?.name)
    }

    @Test
    fun `delete should remove a ballet school`() {
        val school = repository.getById(2)
        println("schoolllllllllllllll $school")
        repository.deleteById(school?.id ?: return)
        val schools = repository.getAll()
        println("schoolsssssssss $schools")
        assertEquals(1, schools.size)
    }
}
