package pt.isel.ballet

import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table

@Table("show")
data class Show(
    @Pk val id: Long,
    val title: String,
    val date: String,
    val duration: Int, // duração em minutos
    //@Column("ballet_School_id") val ballet: BalletSchool,
    @Column("dancers_ids") val dancers: List<Dancer>,
    val level: ShowLevel
)