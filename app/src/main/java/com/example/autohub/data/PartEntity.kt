package com.example.autohub.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "parts")
data class PartEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val partName: String,
    val partNumber: String,
    val oemCode: String = "",
    val carMake: String,
    val carModel: String,
    val yearRange: String,
    val category: String, // "AC & Cooling", "Engine & Mechanical", "Electrical", "Suspension & Brakes", "Body & Trim"
    val condition: String, // "Grade A Refurbished", "Tested Pre-Owned", "Genuine OEM"
    val price: Double,
    val stockQuantity: Int,
    val isFeatured: Boolean = false,
    val description: String = ""
)

@Entity(tableName = "part_reservations")
data class PartReservationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val partId: Long,
    val partName: String,
    val carMakeModel: String,
    val customerName: String,
    val customerPhone: String,
    val quantity: Int = 1,
    val requestType: String = "Reservation", // "Reservation", "Price Quote", "Compatibility Check"
    val status: String = "Pending", // "Pending", "Approved", "Ready for Pickup", "Fulfilled"
    val date: String,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
