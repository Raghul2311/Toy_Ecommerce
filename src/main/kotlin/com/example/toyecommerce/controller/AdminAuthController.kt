
package com.example.toyecommerce.controller

import com.example.toyecommerce.dto.request.LoginRequest
import com.example.toyecommerce.dto.response.LoginResponse
import com.example.toyecommerce.service.AdminAuthService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/admin/auth")
class AdminAuthController(

    private val adminAuthService: AdminAuthService

) {

    @PostMapping("/login")
    fun adminLogin(

        @Valid
        @RequestBody request: LoginRequest

    ): ResponseEntity<LoginResponse> {

        val response = adminAuthService.login(request)

        return ResponseEntity.ok(response)
    }
}
