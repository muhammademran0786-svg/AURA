package com.example.autohub.data

import kotlinx.coroutines.flow.Flow

class AutoHubRepository(private val dao: AutoHubDao) {

    val appointments: Flow<List<AppointmentEntity>> = dao.getAllAppointments()
    val parts: Flow<List<PartEntity>> = dao.getAllParts()
    val featuredParts: Flow<List<PartEntity>> = dao.getFeaturedParts()
    val reservations: Flow<List<PartReservationEntity>> = dao.getAllPartReservations()
    val spareParts: Flow<List<SparePart>> = dao.getAllSpareParts()

    suspend fun addAppointment(appointment: AppointmentEntity): Long {
        return dao.insertAppointment(appointment)
    }

    suspend fun updateAppointment(appointment: AppointmentEntity) {
        dao.updateAppointment(appointment)
    }

    suspend fun deleteAppointment(id: Long) {
        dao.deleteAppointment(id)
    }

    suspend fun getPartById(id: Long): PartEntity? {
        return dao.getPartById(id)
    }

    suspend fun addPart(part: PartEntity) {
        dao.insertPart(part)
    }

    suspend fun updatePart(part: PartEntity) {
        dao.updatePart(part)
    }

    suspend fun deletePart(id: Long) {
        dao.deletePart(id)
    }

    suspend fun createPartReservation(reservation: PartReservationEntity): Long {
        return dao.insertPartReservation(reservation)
    }

    suspend fun updatePartReservation(reservation: PartReservationEntity) {
        dao.updatePartReservation(reservation)
    }

    suspend fun deletePartReservation(id: Long) {
        dao.deletePartReservation(id)
    }
}
