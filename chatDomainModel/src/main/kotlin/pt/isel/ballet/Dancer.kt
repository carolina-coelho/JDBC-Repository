package pt.isel.ballet

import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table

@Table("dancers")
// Representa um bailarino ou bailarina
data class Dancer(
    @Pk val id: Long,
    val name: String,
    val age: Int,
    val role: String,
    val experienceYears: Int,
    @Column("ballet_School_id") val balletSchool: BalletSchool,
    val style: DanceStyle
)

