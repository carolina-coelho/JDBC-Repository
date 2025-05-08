package pt.isel

import pt.isel.ballet.BalletSchool
import pt.isel.ballet.DanceStyle
import pt.isel.chat.Channel
import pt.isel.chat.ChannelType
import pt.isel.chat.User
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


val balletSchool1 = BalletSchool(1L, "Benfica", "Benfica")
val balletSchool2 =BalletSchool(2L, "Sporting", "Lixo")

class FakeResultSet : ResultSet {
    private var cursor = -1
    private val data: List<Map<String, Any>> =
        listOf(
            mapOf(
                "id" to 1L,
                "name" to "Hello, world!",
                "role" to "sapo@gmail.com",
                "experienceYears" to  1,
                "ballet_School_id" to  balletSchool1,
                "style" to DanceStyle.CLASSICAL ,

            ),
            mapOf(
                "id" to 2L,
                "name" to "Hello, world!",
                "role" to "sapo@gmail.com",
                "experienceYears" to  1,
                "ballet_School_id" to  balletSchool2 ,
                "style" to DanceStyle.CLASSICAL,
            )
        )

    override fun next(): Boolean {
        cursor++
        return cursor < data.size
    }

    override fun getLong(columnLabel: String): Long {
        return data[cursor][columnLabel] as? Long ?: 0L
    }

    override fun getString(columnLabel: String): String {
        return data[cursor][columnLabel] as? String ?: ""
    }

    override fun getObject(columnLabel: String?): Any? {
       /* return when (columnLabel) {
            "user_id" -> User(2L, "Alice", "alice@example.com", Date.valueOf("1990-01-01"))  // Simula um objeto de usuário
            "channel_name" -> {
                // Mapeia "channel_name" para o ChannelType correspondente
                val channelType = data[cursor]["channel_name"] as? String ?: "PUBLIC"
                try {
                    // Verifica se o valor é válido, caso contrário utiliza "PUBLIC" como fallback
                    ChannelType.PUBLIC
                } catch (e: IllegalArgumentException) {
                    ChannelType.PUBLIC // Valor default caso o valor de channel_name não seja válido
                }.let {
                    // Retorna um Channel simulado
                    Channel(
                        name = "teste",
                        type = it,
                        createdAt = 1707720000L,
                        isArchived = false,  // Simulando o canal como não arquivado
                        maxMessageLength = 100,
                        maxMembers = 50,
                        isReadOnly = false,
                        lastMessageTimestamp = 1707722600L
                    )
                }
            }
            else -> null
        }

        */
        TODO()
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

    override fun getDate(columnLabel: String?): Date {
        return data[cursor][columnLabel] as? Date ?: java.sql.Date(0)
    }

    override fun getBoolean(p0: Int): Boolean {
        TODO("Not yet implemented")
    }

    override fun getBoolean(columnLabel: String?): Boolean {
        return when (columnLabel) {
            "is_archived" -> data[cursor]["is_archived"] as? Boolean ?: false
            "is_read_only" -> data[cursor]["is_read_only"] as? Boolean ?: false
            else -> false
        }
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

    override fun getInt(columnLabel: String?): Int {
        TODO("Not yet implemented")
    }

    override fun getLong(p0: Int): Long {
        // Ajuste do índice para acessar a linha de dados correta
        return when (p0) {
            1 -> data[cursor]["id"] as? Long ?: 0L // A coluna 1 é "id"
            2 -> data[cursor]["timestamp"] as? Long ?: 0L // A coluna 2 é "timestamp"
            else -> 0L // Caso o índice não seja 1 ou 2, retornamos 0L como valor padrão
        }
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
