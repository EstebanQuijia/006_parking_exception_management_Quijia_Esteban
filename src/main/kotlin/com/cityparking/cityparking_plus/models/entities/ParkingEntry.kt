// src/main/kotlin/com/cityparking.cityparking_plus/models/entities/ParkingEntry.kt
package com.cityparking.cityparking_plus.models.entities // <--- Tu paquete base

import java.time.LocalDateTime
import jakarta.persistence.*

@Entity
@Table(name = "parking_entries")
data class ParkingEntry(
    // id se hereda de BaseEntity. Lo declaramos aquí como 'override var' para que sea
    // parte del constructor principal de la data class y para que la data class
    // sepa que debe usar el 'id' de la clase base.
    override var id: Long = 0, // <--- Este es el id que se usará.

    @Column(unique = true, nullable = false)
    val plate: String,

    @Column(nullable = false)
    val ownerName: String,

    @Column(nullable = false)
    val entryTime: LocalDateTime,

    // Si quieres que createdAt y updateAt sean parte del constructor principal de la data class,
    // también tendrías que sobrescribirlos aquí, pero no es estrictamente necesario si ya están en BaseEntity
    // y no los usas en equals/hashCode de ParkingEntry.
    // override val createdAt: LocalDateTime = LocalDateTime.now(),
    // override val updateAt: LocalDateTime = LocalDateTime.now()

) : BaseEntity() // <--- Simplemente llama al constructor por defecto de BaseEntity sin argumentos.