package com.example.demo.controller

import com.example.demo.controller.config.JwtUtil
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/secure")
class SecureController {

    @GetMapping("/ping")
    fun ping(@RequestHeader("Authorization") authHeader: String?): ResponseEntity<Map<String, Any>> {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("ok" to false, "error" to "Missing or invalid Authorization header"))
        }

        val token = authHeader.removePrefix("Bearer ").trim()
        return if (JwtUtil.validateToken(token)) {
            ResponseEntity.ok(mapOf("ok" to true, "user" to "admin"))
        } else {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("ok" to false, "error" to "Invalid or expired token"))
        }
    }
}
