package com.cityparking.cityparking_plus.exceptions.handlers

import com.cityparking.cityparking_plus.exceptions.BlacklistedPlateException
import com.cityparking.cityparking_plus.exceptions.CarAlreadyParkedException
import com.cityparking.cityparking_plus.exceptions.CarNotFoundException
import com.cityparking.cityparking_plus.exceptions.InvalidPlateFormatException
import com.cityparking.cityparking_plus.exceptions.ParkingFullException
import com.cityparking.cityparking_plus.exceptions.ParkingTimeExceededException
import com.cityparking.cityparking_plus.models.responses.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler : ResponseEntityExceptionHandler() {

    // Funciones helper para crear el ErrorResponse simplificado
    private fun buildErrorResponse(message: String?, status: HttpStatus): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(error = message ?: status.reasonPhrase) // Usamos el mensaje de la excepción o la razón del estado
        return ResponseEntity(errorResponse, status)
    }

    @ExceptionHandler(ParkingFullException::class)
    fun handleParkingFullException(ex: ParkingFullException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(CarAlreadyParkedException::class)
    fun handleCarAlreadyParkedException(ex: CarAlreadyParkedException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(InvalidPlateFormatException::class)
    fun handleInvalidPlateFormatException(ex: InvalidPlateFormatException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(BlacklistedPlateException::class)
    fun handleBlacklistedPlateException(ex: BlacklistedPlateException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.FORBIDDEN)
    }

    @ExceptionHandler(CarNotFoundException::class)
    fun handleCarNotFoundException(ex: CarNotFoundException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(ParkingTimeExceededException::class)
    fun handleParkingTimeExceededException(ex: ParkingTimeExceededException): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(ex.message, HttpStatus.BAD_REQUEST)
    }
}