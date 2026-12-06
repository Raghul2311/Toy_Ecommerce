
package com.example.toyecommerce.repository

import com.example.toyecommerce.entity.AppUser
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<AppUser, Long> {

    fun findByEmailIgnoreCase(email: String): AppUser?

}
