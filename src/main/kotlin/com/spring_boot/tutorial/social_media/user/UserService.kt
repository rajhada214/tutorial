package com.spring_boot.tutorial.social_media.user

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.User
import com.spring_boot.tutorial.social_media.user.Dto.CreateUserRequest
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import com.spring_boot.tutorial.social_media.user.mapper.UserMapper
import org.springframework.stereotype.Service
import java.util.UUID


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
        val user = userRepository.findByUsername(username) ?: throw ResourceNotFoundException("User does not exist")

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