
package com.example.toyecommerce.config

import com.example.toyecommerce.entity.AppUser
import com.example.toyecommerce.enums.UserRole
import com.example.toyecommerce.repository.UserRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class AdminSeeder(

    private val userRepository: UserRepository,

    private val passwordEncoder: PasswordEncoder,

    @Value("\${app.admin.email:}")
    private val adminEmail: String,

    @Value("\${app.admin.password:}")
    private val adminPassword: String,

    @Value("\${app.admin.name:ToyWorld Admin}")
    private val adminName: String

) : CommandLineRunner {

    override fun run(args: Array<String>) {

        // Check whether initial admin credentials are configured
        if (
            adminEmail.isBlank() ||
            adminPassword.isBlank()
        ) {
            println("Initial admin creation skipped.")
            return
        }

        // Check whether admin already exists
        val existingAdmin =
            userRepository.findByEmailIgnoreCase(adminEmail.trim())

        if (existingAdmin != null) {

            println("Admin account already exists.")

            return
        }

        // Create initial admin
        val admin = AppUser(

            fullName = adminName,

            email = adminEmail.trim(),

            passwordHash = passwordEncoder.encode(adminPassword),

            role = UserRole.ADMIN,

            enabled = true
        )

        userRepository.save(admin)

        println("Initial admin account created successfully.")
    }
}
