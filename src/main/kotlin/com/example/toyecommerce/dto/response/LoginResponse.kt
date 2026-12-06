
package com.example.toyecommerce.dto.response

data class LoginResponse(

    val success: Boolean,

    val message: String,

    val adminId: Long? = null,

    val token: String? = null

)
