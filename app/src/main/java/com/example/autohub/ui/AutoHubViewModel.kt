package com.example.autohub.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.autohub.data.AppDatabase
import com.example.autohub.data.AppointmentEntity
import com.example.autohub.data.AutoHubRepository
import com.example.autohub.data.PartEntity
import com.example.autohub.data.PartReservationEntity
import com.example.autohub.data.SparePart
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AutoHubViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AutoHubRepository

    val appointments: StateFlow<List<AppointmentEntity>>
    val allParts: StateFlow<List<PartEntity>>
    val featuredParts: StateFlow<List<PartEntity>>
    val reservations: StateFlow<List<PartReservationEntity>>
    val spareParts: StateFlow<List<SparePart>>

    // Navigation & UI State
    private val _selectedTab = MutableStateFlow(0)
    val selectedTab = _selectedTab.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCarMake = MutableStateFlow("All")
    val selectedCarMake = _selectedCarMake.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _showBookingModal = MutableStateFlow(false)
    val showBookingModal = _showBookingModal.asStateFlow()

    private val _selectedPartForReservation = MutableStateFlow<PartEntity?>(null)
    val selectedPartForReservation = _selectedPartForReservation.asStateFlow()

    private val _appointmentToEdit = MutableStateFlow<AppointmentEntity?>(null)
    val appointmentToEdit = _appointmentToEdit.asStateFlow()

    private val _partToEdit = MutableStateFlow<PartEntity?>(null)
    val partToEdit = _partToEdit.asStateFlow()

    private val _webPreviewUrl = MutableStateFlow<String?>(null)
    val webPreviewUrl = _webPreviewUrl.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage = _snackbarMessage.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AutoHubRepository(database.autoHubDao())

        appointments = repository.appointments.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

        allParts = repository.parts.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

        featuredParts = repository.featuredParts.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

        reservations = repository.reservations.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

        spareParts = repository.spareParts.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
    }

    // Filtered Parts
    val filteredParts: StateFlow<List<PartEntity>> = combine(
        allParts,
        searchQuery,
        selectedCarMake,
        selectedCategory
    ) { partsList, query, make, category ->
        partsList.filter { part ->
            val matchesQuery = query.isBlank() ||
                    part.partName.contains(query, ignoreCase = true) ||
                    part.partNumber.contains(query, ignoreCase = true) ||
                    part.carModel.contains(query, ignoreCase = true)

            val matchesMake = make == "All" || part.carMake.equals(make, ignoreCase = true) || part.carMake.equals("Universal", ignoreCase = true)
            val matchesCategory = category == "All" || part.category.equals(category, ignoreCase = true)

            matchesQuery && matchesMake && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Actions
    fun setTab(index: Int) {
        _selectedTab.value = index
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedCarMake(make: String) {
        _selectedCarMake.value = make
    }

    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    fun openBookingModal(defaultService: String = "") {
        _showBookingModal.value = true
    }

    fun closeBookingModal() {
        _showBookingModal.value = false
    }

    fun openPartReservationModal(part: PartEntity) {
        _selectedPartForReservation.value = part
    }

    fun closePartReservationModal() {
        _selectedPartForReservation.value = null
    }

    fun openWebPreview(url: String) {
        _webPreviewUrl.value = url
    }

    fun closeWebPreview() {
        _webPreviewUrl.value = null
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun bookAppointment(
        name: String,
        phone: String,
        make: String,
        model: String,
        year: String,
        plate: String,
        service: String,
        location: String,
        date: String,
        time: String,
        notes: String
    ) {
        viewModelScope.launch {
            val appointment = AppointmentEntity(
                customerName = name,
                customerPhone = phone,
                vehicleMake = make,
                vehicleModel = model,
                vehicleYear = year,
                licensePlate = plate,
                serviceType = service,
                serviceLocation = location,
                date = date,
                timeSlot = time,
                status = "Confirmed",
                notes = notes
            )
            repository.addAppointment(appointment)
            _showBookingModal.value = false
            _snackbarMessage.value = "AC Service appointment booked successfully!"
        }
    }

    fun reservePart(
        part: PartEntity,
        name: String,
        phone: String,
        quantity: Int,
        requestType: String,
        date: String,
        notes: String
    ) {
        viewModelScope.launch {
            val reservation = PartReservationEntity(
                partId = part.id,
                partName = part.partName,
                carMakeModel = "${part.carMake} ${part.carModel} (${part.yearRange})",
                customerName = name,
                customerPhone = phone,
                quantity = quantity,
                requestType = requestType,
                status = "Pending",
                date = date,
                notes = notes
            )
            repository.createPartReservation(reservation)
            _selectedPartForReservation.value = null
            _snackbarMessage.value = "$requestType submitted for ${part.partName}!"
        }
    }

    fun updateAppointmentStatus(appointment: AppointmentEntity, newStatus: String) {
        viewModelScope.launch {
            repository.updateAppointment(appointment.copy(status = newStatus))
            _snackbarMessage.value = "Appointment updated to $newStatus"
        }
    }

    fun updateReservationStatus(reservation: PartReservationEntity, newStatus: String) {
        viewModelScope.launch {
            repository.updatePartReservation(reservation.copy(status = newStatus))
            _snackbarMessage.value = "Order updated to $newStatus"
        }
    }

    fun deleteAppointment(id: Long) {
        viewModelScope.launch {
            repository.deleteAppointment(id)
            _snackbarMessage.value = "Appointment removed."
        }
    }

    fun deleteReservation(id: Long) {
        viewModelScope.launch {
            repository.deletePartReservation(id)
            _snackbarMessage.value = "Part inquiry removed."
        }
    }

    fun openEditAppointmentModal(appointment: AppointmentEntity) {
        _appointmentToEdit.value = appointment
    }

    fun closeEditAppointmentModal() {
        _appointmentToEdit.value = null
    }

    fun saveAppointmentEdit(appointment: AppointmentEntity) {
        viewModelScope.launch {
            repository.updateAppointment(appointment)
            _appointmentToEdit.value = null
            _snackbarMessage.value = "Service booking updated successfully!"
        }
    }

    fun openEditPartModal(part: PartEntity) {
        _partToEdit.value = part
    }

    fun closeEditPartModal() {
        _partToEdit.value = null
    }

    fun savePartEdit(part: PartEntity) {
        viewModelScope.launch {
            repository.updatePart(part)
            _partToEdit.value = null
            _snackbarMessage.value = "Spare part '${part.partName}' updated!"
        }
    }

    fun deletePart(id: Long) {
        viewModelScope.launch {
            repository.deletePart(id)
            _snackbarMessage.value = "Spare part deleted from inventory."
        }
    }
}
