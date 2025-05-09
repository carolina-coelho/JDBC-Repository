package pt.isel

import pt.isel.ballet.BalletSchool
import pt.isel.ballet.DanceStyle
import java.io.InputStream
import java.io.Reader
import java.math.BigDecimal
import java.net.URL
import java.sql.Array
import java.sql.Blob
import java.sql.Clob
import java.sql.Date
import java.sql.NClob
import java.sql.Ref
import java.sql.ResultSet
import java.sql.ResultSetMetaData
import java.sql.RowId
import java.sql.SQLWarning
import java.sql.SQLXML
import java.sql.Statement
import java.sql.Time
import java.sql.Timestamp
import java.util.Calendar

data class Dancer(
    @Pk val id: Long,
    val name: String,
    val age: Int,
    val role: String,
    val experienceYears: Int,
    @Column("ballet_School_id") val balletSchool: BalletSchool,
    val style: DanceStyle
)

enum class DanceStyle {
    CLASSICAL,
    CONTEMPORARY,
    JAZZ,
    HIP_HOP,
    BALLET
}

class FakeResultSet : ResultSet {
    private var cursor = -1
    private val dancers: List<Map<String, Any>> =
        listOf(
            mapOf(
                "id" to 1L,
                "name" to "Benfica",
                "age" to 19,
                "role" to "Teacher",
                "experienceYears" to 10,
                "ballet_school_id" to 1L,
                "style" to "CLASSICAL",

            ),
            mapOf(
                "id" to 2L,
                "name" to "Portp",
                "age" to 25,
                "role" to "Teacher",
                "experienceYears" to 10,
                "ballet_school_id" to 1L,
                "style" to "CONTEMPORARY",
            ),
        )


    private val BalletSchool: List<Map<String, Any>> =
        listOf(
            mapOf(
                "id" to 1L,
                "name" to "Benfica",
                "age" to 19,
                "role" to "Teacher",
                "experienceYears" to 10,
                "ballet_school_id" to 1L,
                "style" to "CLASSICAL",

                ),
            mapOf(
                "id" to 2L,
                "name" to "Portp",
                "age" to 25,
                "role" to "Teacher",
                "experienceYears" to 10,
                "ballet_school_id" to 1L,
                "style" to "CONTEMPORARY",
            ),
        )

    override fun next(): Boolean {
        cursor++
        return cursor < dancers.size
    }

    override fun getInt(columnLabel: String): Int = dancers[cursor][columnLabel] as Int

    override fun getLong(columnLabel: String): Long {
     return dancers[cursor][columnLabel] as? Long ?: 0L
    }

    override fun getString(columnLabel: String): String = dancers[cursor][columnLabel] as? String ?: ""

    override fun getDate(columnLabel: String): Date = dancers[cursor][columnLabel] as? Date ?: Date(0)

    override fun getBoolean(columnLabel: String?): Boolean = when (columnLabel) {
        "is_archived" -> dancers[cursor]["is_archived"] as? Boolean ?: false
        "is_read_only" -> dancers[cursor]["is_read_only"] as? Boolean ?: false
        else -> false
    }

    override fun getObject(columnLabel: String?): BalletSchool? {
        println("olaaaaa")
        return dancers[cursor][columnLabel] as BalletSchool ?: null
    }

    override fun getFloat(p0: Int): Float {
        TODO("Not yet implemented")
    }

    override fun getFloat(p0: String?): Float {
        TODO("Not yet implemented")
    }

    override fun getDouble(p0: Int): Double {
        TODO("Not yet implemented")
    }

    override fun getDouble(p0: String?): Double {
        TODO("Not yet implemented")
    }

    override fun getBigDecimal(
        p0: Int,
        p1: Int,
    ): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getBigDecimal(
        p0: String?,
        p1: Int,
    ): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getBigDecimal(p0: Int): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getBigDecimal(p0: String?): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getBytes(p0: Int): ByteArray {
        TODO("Not yet implemented")
    }

    override fun getBytes(p0: String?): ByteArray {
        TODO("Not yet implemented")
    }

    override fun getDate(p0: Int): Date {
        TODO("Not yet implemented")
    }

    override fun getBoolean(p0: Int): Boolean {
        TODO("Not yet implemented")
    }

    override fun getByte(p0: Int): Byte {
        TODO("Not yet implemented")
    }

    override fun getByte(p0: String?): Byte {
        TODO("Not yet implemented")
    }

    override fun getShort(p0: Int): Short {
        TODO("Not yet implemented")
    }

    override fun getShort(p0: String?): Short {
        TODO("Not yet implemented")
    }

    override fun getInt(p0: Int): Int {
        TODO("Not yet implemented")
    }

    override fun getLong(p0: Int): Long {
        TODO("Not yet implemented")
    }

    override fun getDate(
        p0: Int,
        p1: Calendar?,
    ): Date {
        TODO("Not yet implemented")
    }

    override fun getDate(
        p0: String?,
        p1: Calendar?,
    ): Date {
        TODO("Not yet implemented")
    }

    override fun getTime(p0: Int): Time {
        TODO("Not yet implemented")
    }

    override fun getTime(p0: String?): Time {
        TODO("Not yet implemented")
    }

    override fun getTime(
        p0: Int,
        p1: Calendar?,
    ): Time {
        TODO("Not yet implemented")
    }

    override fun getTime(
        p0: String?,
        p1: Calendar?,
    ): Time {
        TODO("Not yet implemented")
    }

    override fun getTimestamp(p0: Int): Timestamp {
        TODO("Not yet implemented")
    }

    override fun getTimestamp(p0: String?): Timestamp {
        TODO("Not yet implemented")
    }

    override fun getTimestamp(
        p0: Int,
        p1: Calendar?,
    ): Timestamp {
        TODO("Not yet implemented")
    }

    override fun getTimestamp(
        p0: String?,
        p1: Calendar?,
    ): Timestamp {
        TODO("Not yet implemented")
    }

    override fun getAsciiStream(p0: Int): InputStream {
        TODO("Not yet implemented")
    }

    override fun getAsciiStream(p0: String?): InputStream {
        TODO("Not yet implemented")
    }

    override fun getUnicodeStream(p0: Int): InputStream {
        TODO("Not yet implemented")
    }

    override fun getUnicodeStream(p0: String?): InputStream {
        TODO("Not yet implemented")
    }

    override fun getBinaryStream(p0: Int): InputStream {
        TODO("Not yet implemented")
    }

    override fun getBinaryStream(p0: String?): InputStream {
        TODO("Not yet implemented")
    }

    override fun getWarnings(): SQLWarning {
        TODO("Not yet implemented")
    }

    override fun clearWarnings() {
        TODO("Not yet implemented")
    }

    override fun getCursorName(): String {
        TODO("Not yet implemented")
    }

    override fun getMetaData(): ResultSetMetaData {
        TODO("Not yet implemented")
    }

    override fun getObject(p0: Int): Any {
        TODO("Not yet implemented")
    }

    override fun getObject(
        p0: Int,
        p1: MutableMap<String, Class<*>>?,
    ): Any {
        TODO("Not yet implemented")
    }

    override fun getObject(
        p0: String?,
        p1: MutableMap<String, Class<*>>?,
    ): Any {
        TODO("Not yet implemented")
    }

    override fun <T : Any?> getObject(
        p0: Int,
        p1: Class<T>?,
    ): T {
        TODO("Not yet implemented")
    }

    override fun <T : Any?> getObject(
        p0: String?,
        p1: Class<T>?,
    ): T {
        TODO("Not yet implemented")
    }

    override fun findColumn(p0: String?): Int {
        TODO("Not yet implemented")
    }

    override fun getCharacterStream(p0: Int): Reader {
        TODO("Not yet implemented")
    }

    override fun getCharacterStream(p0: String?): Reader {
        TODO("Not yet implemented")
    }

    override fun isBeforeFirst(): Boolean {
        TODO("Not yet implemented")
    }

    override fun isAfterLast(): Boolean {
        TODO("Not yet implemented")
    }

    override fun isFirst(): Boolean {
        TODO("Not yet implemented")
    }

    override fun isLast(): Boolean {
        TODO("Not yet implemented")
    }

    override fun beforeFirst() {
        TODO("Not yet implemented")
    }

    override fun afterLast() {
        TODO("Not yet implemented")
    }

    override fun first(): Boolean {
        TODO("Not yet implemented")
    }

    override fun last(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getRow(): Int {
        TODO("Not yet implemented")
    }

    override fun absolute(p0: Int): Boolean {
        TODO("Not yet implemented")
    }

    override fun relative(p0: Int): Boolean {
        TODO("Not yet implemented")
    }

    override fun previous(): Boolean {
        TODO("Not yet implemented")
    }

    override fun setFetchDirection(p0: Int) {
        TODO("Not yet implemented")
    }

    override fun getFetchDirection(): Int {
        TODO("Not yet implemented")
    }

    override fun setFetchSize(p0: Int) {
        TODO("Not yet implemented")
    }

    override fun getFetchSize(): Int {
        TODO("Not yet implemented")
    }

    override fun getType(): Int {
        TODO("Not yet implemented")
    }

    override fun getConcurrency(): Int {
        TODO("Not yet implemented")
    }

    override fun rowUpdated(): Boolean {
        TODO("Not yet implemented")
    }

    override fun rowInserted(): Boolean {
        TODO("Not yet implemented")
    }

    override fun rowDeleted(): Boolean {
        TODO("Not yet implemented")
    }

    override fun updateNull(p0: Int) {
        TODO("Not yet implemented")
    }

    override fun updateNull(p0: String?) {
        TODO("Not yet implemented")
    }

    override fun updateBoolean(
        p0: Int,
        p1: Boolean,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBoolean(
        p0: String?,
        p1: Boolean,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateByte(
        p0: Int,
        p1: Byte,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateByte(
        p0: String?,
        p1: Byte,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateShort(
        p0: Int,
        p1: Short,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateShort(
        p0: String?,
        p1: Short,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateInt(
        p0: Int,
        p1: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateInt(
        p0: String?,
        p1: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateLong(
        p0: Int,
        p1: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateLong(
        p0: String?,
        p1: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateFloat(
        p0: Int,
        p1: Float,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateFloat(
        p0: String?,
        p1: Float,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateDouble(
        p0: Int,
        p1: Double,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateDouble(
        p0: String?,
        p1: Double,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBigDecimal(
        p0: Int,
        p1: BigDecimal?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBigDecimal(
        p0: String?,
        p1: BigDecimal?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateString(
        p0: Int,
        p1: String?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateString(
        p0: String?,
        p1: String?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBytes(
        p0: Int,
        p1: ByteArray?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBytes(
        p0: String?,
        p1: ByteArray?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateDate(
        p0: Int,
        p1: Date?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateDate(
        p0: String?,
        p1: Date?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateTime(
        p0: Int,
        p1: Time?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateTime(
        p0: String?,
        p1: Time?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateTimestamp(
        p0: Int,
        p1: Timestamp?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateTimestamp(
        p0: String?,
        p1: Timestamp?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: Int,
        p1: InputStream?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: String?,
        p1: InputStream?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: Int,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: String?,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: Int,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateAsciiStream(
        p0: String?,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: Int,
        p1: InputStream?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: String?,
        p1: InputStream?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: Int,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: String?,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: Int,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBinaryStream(
        p0: String?,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: Int,
        p1: Reader?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: String?,
        p1: Reader?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: Int,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: String?,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: Int,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateCharacterStream(
        p0: String?,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateObject(
        p0: Int,
        p1: Any?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateObject(
        p0: Int,
        p1: Any?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateObject(
        p0: String?,
        p1: Any?,
        p2: Int,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateObject(
        p0: String?,
        p1: Any?,
    ) {
        TODO("Not yet implemented")
    }

    override fun insertRow() {
        TODO("Not yet implemented")
    }

    override fun updateRow() {
        TODO("Not yet implemented")
    }

    override fun deleteRow() {
        TODO("Not yet implemented")
    }

    override fun refreshRow() {
        TODO("Not yet implemented")
    }

    override fun cancelRowUpdates() {
        TODO("Not yet implemented")
    }

    override fun moveToInsertRow() {
        TODO("Not yet implemented")
    }

    override fun moveToCurrentRow() {
        TODO("Not yet implemented")
    }

    override fun getStatement(): Statement {
        TODO("Not yet implemented")
    }

    override fun getRef(p0: Int): Ref {
        TODO("Not yet implemented")
    }

    override fun getRef(p0: String?): Ref {
        TODO("Not yet implemented")
    }

    override fun getBlob(p0: Int): Blob {
        TODO("Not yet implemented")
    }

    override fun getBlob(p0: String?): Blob {
        TODO("Not yet implemented")
    }

    override fun getClob(p0: Int): Clob {
        TODO("Not yet implemented")
    }

    override fun getClob(p0: String?): Clob {
        TODO("Not yet implemented")
    }

    override fun getArray(p0: Int): Array {
        TODO("Not yet implemented")
    }

    override fun getArray(p0: String?): Array {
        TODO("Not yet implemented")
    }

    override fun getURL(p0: Int): URL {
        TODO("Not yet implemented")
    }

    override fun getURL(p0: String?): URL {
        TODO("Not yet implemented")
    }

    override fun updateRef(
        p0: Int,
        p1: Ref?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateRef(
        p0: String?,
        p1: Ref?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: Int,
        p1: Blob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: String?,
        p1: Blob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: Int,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: String?,
        p1: InputStream?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: Int,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateBlob(
        p0: String?,
        p1: InputStream?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: Int,
        p1: Clob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: String?,
        p1: Clob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: Int,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: String?,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: Int,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateClob(
        p0: String?,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateArray(
        p0: Int,
        p1: Array?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateArray(
        p0: String?,
        p1: Array?,
    ) {
        TODO("Not yet implemented")
    }

    override fun getRowId(p0: Int): RowId {
        TODO("Not yet implemented")
    }

    override fun getRowId(p0: String?): RowId {
        TODO("Not yet implemented")
    }

    override fun updateRowId(
        p0: Int,
        p1: RowId?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateRowId(
        p0: String?,
        p1: RowId?,
    ) {
        TODO("Not yet implemented")
    }

    override fun getHoldability(): Int {
        TODO("Not yet implemented")
    }

    override fun isClosed(): Boolean {
        TODO("Not yet implemented")
    }

    override fun updateNString(
        p0: Int,
        p1: String?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNString(
        p0: String?,
        p1: String?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: Int,
        p1: NClob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: String?,
        p1: NClob?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: Int,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: String?,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: Int,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNClob(
        p0: String?,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun getNClob(p0: Int): NClob {
        TODO("Not yet implemented")
    }

    override fun getNClob(p0: String?): NClob {
        TODO("Not yet implemented")
    }

    override fun getSQLXML(p0: Int): SQLXML {
        TODO("Not yet implemented")
    }

    override fun getSQLXML(p0: String?): SQLXML {
        TODO("Not yet implemented")
    }

    override fun updateSQLXML(
        p0: Int,
        p1: SQLXML?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateSQLXML(
        p0: String?,
        p1: SQLXML?,
    ) {
        TODO("Not yet implemented")
    }

    override fun getNString(p0: Int): String {
        TODO("Not yet implemented")
    }

    override fun getNString(p0: String?): String {
        TODO("Not yet implemented")
    }

    override fun getNCharacterStream(p0: Int): Reader {
        TODO("Not yet implemented")
    }

    override fun getNCharacterStream(p0: String?): Reader {
        TODO("Not yet implemented")
    }

    override fun updateNCharacterStream(
        p0: Int,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNCharacterStream(
        p0: String?,
        p1: Reader?,
        p2: Long,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNCharacterStream(
        p0: Int,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    override fun updateNCharacterStream(
        p0: String?,
        p1: Reader?,
    ) {
        TODO("Not yet implemented")
    }

    // Unused methods
    override fun close() {}

    override fun wasNull(): Boolean = false

    override fun getString(p0: Int): String {
        TODO("Not yet implemented")
    }

    override fun <T : Any?> unwrap(p0: Class<T>?): T {
        TODO("Not yet implemented")
    }

    override fun isWrapperFor(iface: Class<*>?): Boolean = false
}
