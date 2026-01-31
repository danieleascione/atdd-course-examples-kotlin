package com.cd.acceptance.examples.accounting

class User(
    val name: String,
    private val password: String,
    private val role: UserRole
) {
    fun validate(password: String): Boolean {
        return this.password == password
    }

    fun hasPermission(role: UserRole): Boolean {
        return this.role == role
    }
}
