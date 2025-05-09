package pt.isel

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.State
import pt.isel.ballet.Dancer
import pt.isel.chat.dao.UserRepositoryJdbc
import java.util.concurrent.TimeUnit

@BenchmarkMode(Mode.AverageTime) // Measure execution time per operation
@OutputTimeUnit(TimeUnit.NANOSECONDS) // Output in nanoseconds
@State(Scope.Benchmark) // Shared state across all threads in the benchmark
open class RepositoryBench {

    // Repository instances
    private val repoJdbc = DancerRepositoryJdbc(FakeConnection())  // Jdbc-based repo
    private val repoReflect = RepositoryReflect<Long, Dancer>(FakeConnection(), Dancer::class)  // Reflection-based repo
    private val repoDynamic = RepositoryDynamic<Long, Dancer>(FakeConnection(), Dancer::class)  // Dynamic repo

    @Benchmark
    fun benchRepositoryJdbcGetAllMessages(): List<Dancer> {
        return repoJdbc.getAll()  // Benchmark for JDBC-based repository
    }

    @Benchmark
    fun benchRepositoryReflectGetAllMessages(): List<Dancer> {
        return repoReflect.getAll()  // Benchmark for Reflection-based repository
    }

    @Benchmark
    fun benchRepositoryDynamicGetAllMessages(): List<Dancer> {
        return repoDynamic.getAll()  // Benchmark for Dynamic repository
    }
}
