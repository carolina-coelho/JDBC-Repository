package pt.isel

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.State
import pt.isel.chat.User
import pt.isel.chat.dao.UserRepositoryJdbc
import java.util.concurrent.TimeUnit

@BenchmarkMode(Mode.AverageTime) // Measure execution time per operation
@OutputTimeUnit(TimeUnit.NANOSECONDS) // Output in nanoseconds
@State(Scope.Benchmark) // Shared state across all threads in the benchmark
open class RepositoryBench {

    // Repository instances
    private val repoJdbc = UserRepositoryJdbc(FakeConnection())  // Jdbc-based repo
    private val repoReflect = RepositoryReflect<Long, User>(FakeConnection(), User::class)  // Reflection-based repo
    private val repoDynamic = RepositoryDynamic<Long, User>(FakeConnection(), User::class)  // Dynamic repo

    @Benchmark
    fun benchRepositoryJdbcGetAllMessages(): List<User> {
        return repoJdbc.getAll()  // Benchmark for JDBC-based repository
    }

    @Benchmark
    fun benchRepositoryReflectGetAllMessages(): List<User> {
        return repoReflect.getAll()  // Benchmark for Reflection-based repository
    }

    @Benchmark
    fun benchRepositoryDynamicGetAllMessages(): List<User> {
        return repoDynamic.getAll()  // Benchmark for Dynamic repository
    }
}
