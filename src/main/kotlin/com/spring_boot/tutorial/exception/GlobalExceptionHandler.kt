package com.spring_boot.tutorial.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(
        ex: ConstraintViolationException
    ): ResponseEntity<ApiError> {
        return ResponseEntity.badRequest().body(
            ApiError(
                statusCode = HttpStatus.BAD_REQUEST.value(),
                message = ex.message!!,
                statusMessage = "Invalid parameter"
            )
        )
    }

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleConstraintViolation(
        ex: ResourceNotFoundException
    ): ResponseEntity<ApiError> {
        return ResponseEntity.badRequest().body(
            ApiError(
                statusCode = HttpStatus.NOT_FOUND.value(),
                message = ex.message ?: "Resource not found",
                statusMessage = "Resource not found"
            )
        )
    }

}

class BadRequestException(
    message: String,
) : RuntimeException()

class ConstraintViolationException(
    message: String
) : RuntimeException(message)

class ResourceNotFoundException(
    message: String
) : RuntimeException(message)

class ApiError(
    var statusCode: Int,
    var statusMessage: String,
    var message: String,
)