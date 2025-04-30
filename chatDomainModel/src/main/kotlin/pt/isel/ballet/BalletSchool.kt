package pt.isel.ballet
import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table
import pt.isel.chat.Channel

@Table("balletschools")
data class BalletSchool(
    @Pk val id : Long,
    val name: String,
    val location: String
)