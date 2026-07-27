package com.example.autohub.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spare_parts")
data class SparePart(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val partName: String,
    val category: String,
    val quantity: Int,
    val price: Double
)
