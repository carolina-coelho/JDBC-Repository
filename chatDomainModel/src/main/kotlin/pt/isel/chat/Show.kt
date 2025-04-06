import pt.isel.Pk
import pt.isel.chat.Dancer

data class Show(
    @Pk val id: Long,
    val title: String,
    val date: String,
    val duration: Int, // duração em minutos
    val performers: List<Dancer>
)