package com.spring_boot.tutorial.social_media.user

import com.spring_boot.tutorial.social_media.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, String> {
    fun findByUsername(username: String): User?
}