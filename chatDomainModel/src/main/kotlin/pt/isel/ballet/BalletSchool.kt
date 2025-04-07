package pt.isel.ballet
import pt.isel.Pk
import pt.isel.Table

@Table("balletschool")
data class BalletSchool(
    @Pk val id : Long,
    val name: String,
    val location: String,
    val dancers: List<Dancer>,
    val shows: List<Show>
)