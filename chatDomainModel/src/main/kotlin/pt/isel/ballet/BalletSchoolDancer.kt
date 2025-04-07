package pt.isel.ballet

import pt.isel.Column
import pt.isel.Pk
import pt.isel.Table

@Table("balletSchool_dancer")
data class BalletSchoolDancer(
    @Pk @Column("school_id") val school: BalletSchool,
    @Pk @Column("dancer_id") val dancer: Dancer
)
