
package com.example.toyecommerce.entity

import com.example.toyecommerce.enums.UserRole
import jakarta.persistence.*

@Entity
@Table(name = "users")
class AppUser(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var fullName: String = "",

    @Column(nullable = false, unique = true)
    var email: String = "",

    @Column(nullable = false)
    var passwordHash: String? = "",

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: UserRole = UserRole.CUSTOMER,

    @Column(nullable = false)
    var enabled: Boolean = true
)
