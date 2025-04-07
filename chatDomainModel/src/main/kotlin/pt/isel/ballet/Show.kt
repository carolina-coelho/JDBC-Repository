package pt.isel.ballet

import pt.isel.Pk
import pt.isel.Table

@Table("show")
data class Show(
    @Pk val id: Long,
    val title: String,
    val date: String,
    val duration: Int, // duração em minutos
    val performers: List<Dancer>,
    val level: ShowLevel
)