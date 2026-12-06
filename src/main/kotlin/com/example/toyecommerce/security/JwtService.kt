
package com.example.toyecommerce.security

import com.example.toyecommerce.entity.AppUser
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jws
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date

@Service
class JwtService(

    @Value("\${app.jwt.secret}")
    private val secret: String

) {

    private val signingKey by lazy {
        Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(secret)
        )
    }

    fun generateToken(user: AppUser): String {

        val currentTime = System.currentTimeMillis()

        return Jwts.builder()
            .subject(user.id.toString())
            .claim("email", user.email)
            .claim("role", user.role.name)
            .issuedAt(Date(currentTime))
            .expiration(Date(currentTime + 24 * 60 * 60 * 1000))
            .signWith(signingKey)
            .compact()
    }

    fun parseToken(token: String): Jws<Claims> {

        return Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
    }
}
