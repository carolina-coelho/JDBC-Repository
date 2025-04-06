package pt.isel.chat
import Show
import pt.isel.Pk

data class BalletSchool(
    @Pk val id : Long,
    val name: String,
    val location: String,
    val dancers: List<Dancer>,
    val shows: List<Show>
)