package com.example.autohub.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerName: String,
    val customerPhone: String,
    val vehicleMake: String,
    val vehicleModel: String,
    val vehicleYear: String,
    val licensePlate: String,
    val serviceType: String,
    val serviceLocation: String, // e.g. "Cool Waves Main Workshop - Bay 2", "Mobile AC Service Van"
    val date: String,
    val timeSlot: String,
    val status: String = "Confirmed", // "Confirmed", "In Workshop", "Completed", "Cancelled"
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
