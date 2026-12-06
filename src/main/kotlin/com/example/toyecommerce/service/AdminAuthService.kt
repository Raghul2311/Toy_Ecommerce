
package com.example.toyecommerce.service
import com.example.toyecommerce.enums.UserRole
import com.example.toyecommerce.dto.request.LoginRequest
import com.example.toyecommerce.dto.response.LoginResponse
import com.example.toyecommerce.repository.UserRepository
import com.example.toyecommerce.security.JwtService
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AdminAuthService(

    private val userRepository: UserRepository,

    private val passwordEncoder: PasswordEncoder,

    private val jwtService: JwtService

) {

    fun login(request: LoginRequest): LoginResponse {

        // Find admin using email
        val admin = userRepository
            .findByEmailIgnoreCase(request.email.trim())

        // Check email, role, account status and password
        if (
            admin == null ||
            admin.role != UserRole.ADMIN ||
            !admin.enabled ||
            !passwordEncoder.matches(
                request.password,
                admin.passwordHash
            )
        ) {

            throw BadCredentialsException(
                "Invalid email or password"
            )
        }

        // Generate JWT token
        val token = jwtService.generateToken(admin)

        // Return successful response
        return LoginResponse(

            success = true,

            message = "Admin login successful",

            adminId = admin.id,

            token = token

        )
    }
}
