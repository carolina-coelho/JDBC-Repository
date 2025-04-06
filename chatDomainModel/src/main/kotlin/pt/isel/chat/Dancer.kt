package pt.isel.chat

import pt.isel.Pk

// Representa um bailarino ou bailarina
data class Dancer(
    @Pk val id: Long,
    val name: String,
    val age: Int,
    val role: String,
    val experienceYears: Int
)