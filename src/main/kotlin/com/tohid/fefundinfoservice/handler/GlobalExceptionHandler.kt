package com.tohid.fefundinfoservice.handler

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException::class)
    fun handleRuntimeException(ex: RuntimeException): ResponseEntity<Map<String, String>> {
        val errorBody =
            mapOf(
                "error" to "Internal Server Error",
                "message" to (ex.message ?: "An unexpected error occurred"),
            )
        return ResponseEntity(errorBody, HttpStatus.INTERNAL_SERVER_ERROR)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleJsonErrors(ex: HttpMessageNotReadableException): ResponseEntity<Map<String, String>> =
        ResponseEntity(
            mapOf("error" to "Bad Request", "message" to "Invalid JSON format"),
            HttpStatus.BAD_REQUEST,
        )
}
