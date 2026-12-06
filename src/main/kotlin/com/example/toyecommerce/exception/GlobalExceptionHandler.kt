
package com.example.toyecommerce.exception

import com.example.toyecommerce.dto.response.LoginResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(BadCredentialsException::class)
    fun handleBadCredentials(
        exception: BadCredentialsException
    ): ResponseEntity<LoginResponse> {

        val response = LoginResponse(

            success = false,

            message = "Invalid email or password",

            adminId = null,

            token = null
        )

        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(response)
    }
}
