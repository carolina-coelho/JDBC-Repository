package pt.isel.chat

import Show
import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table

@Table("balletSchool_show")
data class BalletSchoolShow(
    @Pk @Column("school_id") val school: BalletSchool,
    @Pk @Column("show_id") val show: Show
)
