package pt.isel.ballet

import pt.isel.Pk
import pt.isel.Table

@Table("dancer")
// Representa um bailarino ou bailarina
data class Dancer(
    @Pk val id: Long,
    val name: String,
    val age: Int,
    val role: String,
    val experienceYears: Int,
    val style: DanceStyle
)