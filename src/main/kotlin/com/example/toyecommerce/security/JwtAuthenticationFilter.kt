
package com.example.toyecommerce.security

import io.jsonwebtoken.JwtException
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(

    private val jwtService: JwtService

) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        val authHeader = request.getHeader("Authorization")

        if (
            authHeader != null &&
            authHeader.startsWith("Bearer ")
        ) {

            val token = authHeader.substring(7)

            try {

                val claims = jwtService.parseToken(token).payload

                val adminId = claims.subject
                val role = claims["role"] as? String

                if (
                    adminId.isNotBlank() &&
                    role == "ADMIN" &&
                    SecurityContextHolder.getContext().authentication == null
                ) {

                    val authentication =
                        UsernamePasswordAuthenticationToken(
                            adminId,
                            null,
                            listOf(
                                SimpleGrantedAuthority("ROLE_ADMIN")
                            )
                        )

                    SecurityContextHolder.getContext()
                        .authentication = authentication
                }

            } catch (ex: JwtException) {

                SecurityContextHolder.clearContext()

            } catch (ex: IllegalArgumentException) {

                SecurityContextHolder.clearContext()
            }
        }

        filterChain.doFilter(request, response)
    }
}
