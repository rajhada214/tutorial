package com.spring_boot.tutorial.social_media.user

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Repository
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime
import java.util.UUID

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


@Service
class UserService(
    private val userRepository: UserRepository,
) {
    fun createUser(req: CreateUserRequest): UserResponse {
        val isUserNameExists = userRepository.findByUsername(req.username) != null
        if (isUserNameExists) {
            throw ConstraintViolationException("User name is already taken")
        }
        val savedUser =
            userRepository.save(User(username = req.username, email = req.email, bio = req.bio, name = req.name))

        return UserMapper.mapUserToResponse(savedUser)
    }

    fun getUserByUsername(username: String): UserResponse {
        val user = userRepository.findByUsername(username)
            ?: throw ResourceNotFoundException("User does not exist")

        return UserMapper.mapUserToResponse(user)
    }

    fun getUserByUserId(id: String): UserResponse {
        val isInvalidUUID = runCatching {
            UUID.fromString(id)
        }.isFailure

        if (isInvalidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }

        val user = userRepository.findById(id).orElseThrow {
            ResourceNotFoundException("User does not exist")
        }

        return UserMapper.mapUserToResponse(user)
    }

    fun getAllUsers(): List<UserResponse> {
        return userRepository.findAll().map { u ->
            UserMapper.mapUserToResponse(u)
        }
    }
}

@Repository
interface UserRepository : JpaRepository<User, String> {
    fun findByUsername(username: String): User?
}

class UserMapper {
    companion object {
        fun mapUserToResponse(user: User): UserResponse {
            return UserResponse(
                id = user.id,
                username = user.username,
                email = user.email,
                bio = user.bio,
                name = user.name,
                createdAt = user.createdAt,
                updatedAt = user.updatedAt,
                isDeleted = user.isDeleted,
            )
        }
    }
}

data class CreateUserRequest(
    var username: String, var name: String, var bio: String, var email: String
)

data class UserResponse(
    var id: String?,
    var username: String?,
    var email: String?,
    var bio: String?,
    var name: String?,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false
)