package com.cityparking.cityparking_plus.models.entities // <--- Tu paquete base

import jakarta.persistence.Column
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import java.time.LocalDateTime

@MappedSuperclass
abstract class BaseEntity { // <--- NO hay constructor principal aquí
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0 // Declarado directamente en el cuerpo de la clase

    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "updated_at")
    val updateAt: LocalDateTime = LocalDateTime.now()
}