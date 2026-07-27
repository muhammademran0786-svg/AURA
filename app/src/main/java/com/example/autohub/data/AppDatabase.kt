package com.example.autohub.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [AppointmentEntity::class, PartEntity::class, PartReservationEntity::class, SparePart::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun autoHubDao(): AutoHubDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "autohub_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateInitialData(database.autoHubDao())
                    }
                }
            }
        }

        private suspend fun populateInitialData(dao: AutoHubDao) {
            // Seed Imran Old Motors Parts
            val seedParts = listOf(
                PartEntity(
                    partName = "Denso AC Compressor Assembly",
                    partNumber = "IMP-AC-88310",
                    oemCode = "88310-02710",
                    carMake = "Toyota",
                    carModel = "Corolla / Camry",
                    yearRange = "2012-2020",
                    category = "AC & Cooling",
                    condition = "Grade A Refurbished",
                    price = 145.00,
                    stockQuantity = 4,
                    isFeatured = true,
                    description = "Tested high-pressure AC compressor unit with clutch assembly. Vacuum pressure tested and re-sealed by Imran Old Motors certified technicians."
                ),
                PartEntity(
                    partName = "Sanden Heavy Duty AC Compressor",
                    partNumber = "IMP-AC-SD7H15",
                    oemCode = "SD7H15-4711",
                    carMake = "Universal",
                    carModel = "Multi-Fit / Custom SUV",
                    yearRange = "2010-2022",
                    category = "AC & Cooling",
                    condition = "Tested Pre-Owned",
                    price = 120.00,
                    stockQuantity = 6,
                    isFeatured = true,
                    description = "Universal 7-cylinder heavy duty AC compressor suitable for custom installations, vans, and SUVs. Pre-lubricated with PAG oil."
                ),
                PartEntity(
                    partName = "Genuine Evaporator Cooling Coil",
                    partNumber = "IMP-AC-80211",
                    oemCode = "80211-SNA-A01",
                    carMake = "Honda",
                    carModel = "Civic / CR-V",
                    yearRange = "2014-2021",
                    category = "AC & Cooling",
                    condition = "Grade A Refurbished",
                    price = 65.00,
                    stockQuantity = 3,
                    isFeatured = false,
                    description = "Aluminum high-efficiency AC cooling evaporator core. Pressure tested to 350 PSI. Direct fit for Honda dashboard AC box."
                ),
                PartEntity(
                    partName = "Parallel Flow AC Condenser with Drier",
                    partNumber = "IMP-AC-92100",
                    oemCode = "92100-3TA0A",
                    carMake = "Nissan",
                    carModel = "Altima / Sentra",
                    yearRange = "2013-2019",
                    category = "AC & Cooling",
                    condition = "Tested Pre-Owned",
                    price = 85.00,
                    stockQuantity = 5,
                    isFeatured = false,
                    description = "Cleaned and flushed OEM aluminum condenser unit with integrated receiver drier. Maximum heat exchange rating."
                ),
                PartEntity(
                    partName = "High Torque Starter Motor",
                    partNumber = "IMP-EL-36100",
                    oemCode = "36100-2E100",
                    carMake = "Hyundai",
                    carModel = "Tucson / Elantra",
                    yearRange = "2015-2022",
                    category = "Electrical",
                    condition = "Grade A Refurbished",
                    price = 75.00,
                    stockQuantity = 8,
                    isFeatured = false,
                    description = "Re-brushed and bench-tested 1.2kW starter motor motor unit. Instant engagement solenoid included."
                ),
                PartEntity(
                    partName = "130 Amp Heavy Duty Alternator",
                    partNumber = "IMP-EL-104210",
                    oemCode = "104210-3510",
                    carMake = "Ford",
                    carModel = "Ranger / F-150",
                    yearRange = "2011-2018",
                    category = "Electrical",
                    condition = "Tested Pre-Owned",
                    price = 95.00,
                    stockQuantity = 2,
                    isFeatured = false,
                    description = "Tested voltage output at 14.4V steady under load. Dual internal cooling fans."
                ),
                PartEntity(
                    partName = "Complete Engine Cylinder Head Assembly",
                    partNumber = "IMP-EG-11101",
                    oemCode = "11101-21030",
                    carMake = "Toyota",
                    carModel = "Yaris / Vitz (1NZ-FE)",
                    yearRange = "2008-2017",
                    category = "Engine & Mechanical",
                    condition = "Genuine OEM",
                    price = 320.00,
                    stockQuantity = 2,
                    isFeatured = true,
                    description = "Inspected and pressure-tested 16-valve cylinder head. Includes camshafts, valves, and fresh valve stem seals."
                ),
                PartEntity(
                    partName = "Automatic Gearbox Valve Body Unit",
                    partNumber = "IMP-EG-27200",
                    oemCode = "27200-PWR-010",
                    carMake = "Honda",
                    carModel = "Fit / Accord",
                    yearRange = "2009-2016",
                    category = "Engine & Mechanical",
                    condition = "Grade A Refurbished",
                    price = 210.00,
                    stockQuantity = 1,
                    isFeatured = false,
                    description = "Ultrasonically cleaned CVT transmission valve body with tested linear solenoids."
                ),
                PartEntity(
                    partName = "Dual Piston Front Brake Caliper Set",
                    partNumber = "IMP-BR-002420",
                    oemCode = "A0024202283",
                    carMake = "Mercedes-Benz",
                    carModel = "C-Class W204",
                    yearRange = "2008-2015",
                    category = "Suspension & Brakes",
                    condition = "Tested Pre-Owned",
                    price = 130.00,
                    stockQuantity = 3,
                    isFeatured = false,
                    description = "Pair of left and right front brake calipers with smooth slide pins and fresh dust boots."
                ),
                PartEntity(
                    partName = "Digital Dual-Zone Climate Control Switch Panel",
                    partNumber = "IMP-EL-641192",
                    oemCode = "64119223050",
                    carMake = "BMW",
                    carModel = "3 Series E90 / E92",
                    yearRange = "2006-2013",
                    category = "Electrical",
                    condition = "Genuine OEM",
                    price = 110.00,
                    stockQuantity = 4,
                    isFeatured = true,
                    description = "Flawless LCD display unit and button cluster for BMW automatic climate control system."
                )
            )
            dao.insertAllParts(seedParts)

            // Seed Cool Waves Appointments
            val seedAppointments = listOf(
                AppointmentEntity(
                    customerName = "Ahmed Al-Mansoor",
                    customerPhone = "+971 50 123 4567",
                    vehicleMake = "Toyota",
                    vehicleModel = "Land Cruiser",
                    vehicleYear = "2020",
                    licensePlate = "DXB 48291",
                    serviceType = "Complete AC Overhaul & R134a Gas Refill",
                    serviceLocation = "Cool Waves Main Workshop (Bay 1)",
                    date = "Today",
                    timeSlot = "02:30 PM",
                    status = "Confirmed",
                    notes = "Rear cabin AC cooling insufficient. Needs leak test and compressor inspection."
                ),
                AppointmentEntity(
                    customerName = "Sara Khan",
                    customerPhone = "+971 55 987 6543",
                    vehicleMake = "Honda",
                    vehicleModel = "Civic",
                    vehicleYear = "2021",
                    licensePlate = "SHJ 10384",
                    serviceType = "AC Filter Replacement & Antibacterial Duct Clean",
                    serviceLocation = "Cool Waves Mobile AC Van Service",
                    date = "Tomorrow",
                    timeSlot = "10:00 AM",
                    status = "Scheduled",
                    notes = "Musty odor coming from dashboard vents when turning on air conditioner."
                )
            )
            for (appt in seedAppointments) {
                dao.insertAppointment(appt)
            }

            // Seed Part Reservation
            val seedReservation = PartReservationEntity(
                partId = 1,
                partName = "Denso AC Compressor Assembly",
                carMakeModel = "Toyota Corolla 2018",
                customerName = "Tariq Mahmood",
                customerPhone = "+971 52 444 8899",
                quantity = 1,
                requestType = "Reservation",
                status = "Ready for Pickup",
                date = "Today",
                notes = "Held at Imran Old Motors Counter for cash pickup."
            )
            dao.insertPartReservation(seedReservation)

            // Seed Spare Parts Table
            val seedSpareParts = listOf(
                SparePart(partName = "AC Compressor Belt", category = "AC & Cooling", quantity = 15, price = 25.00),
                SparePart(partName = "Synthetic Engine Oil 5W-30", category = "Engine & Mechanical", quantity = 30, price = 45.00),
                SparePart(partName = "High Performance Air Filter", category = "Filters", quantity = 20, price = 18.50),
                SparePart(partName = "Ceramic Front Brake Pads", category = "Suspension & Brakes", quantity = 12, price = 65.00),
                SparePart(partName = "12V Heavy Duty Car Battery", category = "Electrical", quantity = 8, price = 110.00)
            )
            dao.insertAllSpareParts(seedSpareParts)
        }
    }
}
