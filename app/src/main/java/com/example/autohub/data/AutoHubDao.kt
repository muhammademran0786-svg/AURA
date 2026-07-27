package com.example.autohub.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AutoHubDao {

    // Appointments (Cool Waves)
    @Query("SELECT * FROM appointments ORDER BY timestamp DESC")
    fun getAllAppointments(): Flow<List<AppointmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: AppointmentEntity): Long

    @Update
    suspend fun updateAppointment(appointment: AppointmentEntity)

    @Query("DELETE FROM appointments WHERE id = :id")
    suspend fun deleteAppointment(id: Long)

    // Parts Inventory (Imran Old Motors)
    @Query("SELECT * FROM parts ORDER BY id ASC")
    fun getAllParts(): Flow<List<PartEntity>>

    @Query("SELECT * FROM parts WHERE isFeatured = 1")
    fun getFeaturedParts(): Flow<List<PartEntity>>

    @Query("SELECT * FROM parts WHERE id = :partId")
    suspend fun getPartById(partId: Long): PartEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPart(part: PartEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllParts(parts: List<PartEntity>)

    @Update
    suspend fun updatePart(part: PartEntity)

    @Query("DELETE FROM parts WHERE id = :id")
    suspend fun deletePart(id: Long)

    // Part Reservations & Quotes
    @Query("SELECT * FROM part_reservations ORDER BY timestamp DESC")
    fun getAllPartReservations(): Flow<List<PartReservationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPartReservation(reservation: PartReservationEntity): Long

    @Update
    suspend fun updatePartReservation(reservation: PartReservationEntity)

    @Query("DELETE FROM part_reservations WHERE id = :id")
    suspend fun deletePartReservation(id: Long)

    // SparePart Table Queries
    @Query("SELECT * FROM spare_parts ORDER BY id ASC")
    fun getAllSpareParts(): Flow<List<SparePart>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSparePart(sparePart: SparePart): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSpareParts(spareParts: List<SparePart>)

    @Update
    suspend fun updateSparePart(sparePart: SparePart)

    @Query("DELETE FROM spare_parts WHERE id = :id")
    suspend fun deleteSparePart(id: Long)
}
