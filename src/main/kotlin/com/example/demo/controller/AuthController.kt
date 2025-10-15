package com.example.demo.controller

import com.example.demo.controller.config.JwtUtil
import com.example.demo.dto.LoginRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController {

    @PostMapping("/login")
    fun login(@RequestBody credentials: LoginRequest): ResponseEntity<Map<String, String>> {
        val username = credentials.username
        val password = credentials.password

        if (username == "admin" && password == "password") {
            val token = JwtUtil.generateToken(username)
            return ResponseEntity.ok(mapOf("token" to token))
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
    }
}