package com.cityparking.cityparking_plus.repositories

import com.cityparking.cityparking_plus.models.entities.ParkingEntry
import com.cityparking.plus.models.entities.ParkingEntry // <--- Importación CORRECTA de ParkingEntry
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface ParkingRepository : JpaRepository<ParkingEntry, Long> {
    fun findByPlate(plate: String): Optional<ParkingEntry>
    fun existsByPlate(plate: String): Boolean
    fun count(): Long
}