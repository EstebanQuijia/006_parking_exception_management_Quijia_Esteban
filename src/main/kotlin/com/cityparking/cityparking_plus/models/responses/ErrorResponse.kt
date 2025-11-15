package com.cityparking.cityparking_plus.models.responses

// Si quieres usar el patrón exacto de tu otro proyecto para ErrorResponse, sería así:
data class ErrorResponse(
    val error: String? // Un solo campo 'error' que puede ser nulo
)