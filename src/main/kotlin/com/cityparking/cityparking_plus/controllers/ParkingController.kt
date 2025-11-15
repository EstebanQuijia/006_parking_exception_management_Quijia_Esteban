package com.cityparking.cityparking_plus.controllers

import com.cityparking.plus.models.ParkingEntry
import com.cityparking.plus.services.ParkingService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// DTO para la entrada, para no exponer la entidad ParkingEntry directamente en el request body
data class ParkingEntryRequest(
    val plate: String,
    val ownerName: String
)

@RestController
@RequestMapping("/parking/entries")
class ParkingController(private val parkingService: ParkingService) {

    // a) Registrar entrada
    @PostMapping
    fun registerEntry(@RequestBody request: ParkingEntryRequest): ResponseEntity<ParkingEntry> {
        val newEntry = parkingService.registerEntry(request.plate, request.ownerName)
        return ResponseEntity(newEntry, HttpStatus.CREATED)
    }

    // b) Consultar auto por placa
    @GetMapping("/{plate}")
    fun getParkingEntryByPlate(@PathVariable plate: String): ResponseEntity<ParkingEntry> {
        val parkingEntry = parkingService.getParkingEntryByPlate(plate)
        return ResponseEntity(parkingEntry, HttpStatus.OK)
    }

    // c) Registrar salida
    @DeleteMapping("/{plate}")
    fun registerExit(@PathVariable plate: String): ResponseEntity<ParkingEntry> {
        val exitedEntry = parkingService.registerExit(plate)
        return ResponseEntity(exitedEntry, HttpStatus.OK)
    }
}