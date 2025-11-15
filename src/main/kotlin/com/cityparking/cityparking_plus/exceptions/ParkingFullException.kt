package com.cityparking.cityparking_plus.exceptions // Ajusta tu paquete

class ParkingFullException(message: String = "El parqueadero está lleno. Capacidad máxima alcanzada.") : RuntimeException(message)
//                                   ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ <-- Esto es lo que falta