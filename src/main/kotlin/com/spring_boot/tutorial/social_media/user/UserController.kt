package com.spring_boot.tutorial.social_media.user

import com.spring_boot.tutorial.social_media.user.Dto.CreateUserRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/user")
class UserController(
    private val userService: UserService,
) {
    @PostMapping
    fun createUser(
        @RequestBody req: CreateUserRequest
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(userService.createUser(req))
    }

    @GetMapping("/find-by-username")
    fun getUserByUserName(
        @RequestParam username: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(userService.getUserByUsername(username))
    }

    @GetMapping("/find-by-id")
    fun getUserById(
        @RequestParam id: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(userService.getUserByUserId(id))
    }

    @GetMapping("/all")
    fun getAllUsers(): ResponseEntity<Any> {
        return ResponseEntity.ok(userService.getAllUsers())
    }
}