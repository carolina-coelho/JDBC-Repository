package pt.isel.chat

import Show
import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table

@Table("show_performer")
data class ShowPerformer(
    @Pk @Column("show_id") val show: Show,
    @Pk @Column("dancer_id") val dancer: Dancer
)
