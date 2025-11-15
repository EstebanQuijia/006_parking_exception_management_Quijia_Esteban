package com.cityparking.cityparking_plus.services

import com.cityparking.cityparking_plus.exceptions.BlacklistedPlateException
import com.cityparking.cityparking_plus.exceptions.CarAlreadyParkedException
import com.cityparking.cityparking_plus.exceptions.CarNotFoundException
import com.cityparking.cityparking_plus.exceptions.InvalidPlateFormatException
import com.cityparking.cityparking_plus.exceptions.ParkingFullException
import com.cityparking.cityparking_plus.exceptions.ParkingTimeExceededException
import com.cityparking.cityparking_plus.models.entities.ParkingEntry // <--- Correcta
import com.cityparking.cityparking_plus.repositories.ParkingRepository // <--- Correcta

// Estas líneas deben ser ELIMINADAS porque están duplicadas y usan el paquete incorrecto 'com.cityparking.plus'
// import com.cityparking.plus.exceptions.*
// import com.cityparking.plus.models.entities.ParkingEntry // <--- Importación CORRECTA de ParkingEntry
// import com.cityparking.plus.repositories.ParkingRepository

import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.Duration

// ... el resto del código del ParkingService (que ya está bien) ...

@Service
class ParkingService(private val parkingRepository: ParkingRepository) {

    private val MAX_CAPACITY = 20
    private val PLATE_REGEX = Regex("^[A-Z]{3}-\\d{4}$") // AAA-1234
    private val BLACKLISTED_PLATES = setOf("AAA-0001", "BBB-0002")
    private val MAX_PARKING_HOURS = 8L

    fun registerEntry(plate: String, ownerName: String): ParkingEntry {
        if (parkingRepository.count() >= MAX_CAPACITY) {
            throw ParkingFullException()
        }
        if (parkingRepository.existsByPlate(plate)) {
            throw CarAlreadyParkedException()
        }
        if (!plate.matches(PLATE_REGEX)) {
            throw InvalidPlateFormatException()
        }
        if (BLACKLISTED_PLATES.contains(plate)) {
            throw BlacklistedPlateException()
        }

        val newEntry = ParkingEntry(
            plate = plate.uppercase(),
            ownerName = ownerName,
            entryTime = LocalDateTime.now()
        )
        return parkingRepository.save(newEntry)
    }

    fun getParkingEntryByPlate(plate: String): ParkingEntry {
        return parkingRepository.findByPlate(plate)
            .orElseThrow { CarNotFoundException() }
    }

    fun registerExit(plate: String): ParkingEntry {
        val parkingEntry = parkingRepository.findByPlate(plate)
            .orElseThrow { CarNotFoundException() }

        val currentTime = LocalDateTime.now()
        val duration = Duration.between(parkingEntry.entryTime, currentTime)

        if (duration.toHours() > MAX_PARKING_HOURS) {
            throw ParkingTimeExceededException()
        }

        parkingRepository.delete(parkingEntry)
        return parkingEntry
    }
}