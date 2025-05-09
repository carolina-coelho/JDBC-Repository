package pt.isel.chat.dao

import pt.isel.Repository
import pt.isel.RepositoryDynamic
import pt.isel.RepositoryReflect
import pt.isel.ballet.Dancer;
import java.sql.Connection
import java.sql.ResultSet

class DancerRepositoryJdbc(
    connection: Connection
): RepositoryReflect<Long, Dancer>(connection, Dancer::class.java) {

    override fun mapRowToEntity(rs: ResultSet): Dancer {
        return Dancer(
            id = rs.getLong(1),
            name = rs.getString("name"),
            age = rs.getInt("age"),
            role = rs.getString("role"),
            experienceYears = rs.getInt("experienceYears"),
            balletSchool = rs.getObject("ballet_school_id"),
            style = rs.getString("style")

        )
    }

}
