package com.spring_boot.tutorial.social_media.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import java.time.LocalDateTime

@Entity
@Table(name = "user_tbl")
class User(
    @Id
    @UuidGenerator
    @Column(nullable = false, updatable = false)
    var id: String? = null,

    @Column(nullable = false, unique = true, length = 255)
    var username: String? = null,
    var email: String? = null,
    var bio: String? = null,
    var name: String? = null,

    @OneToMany(mappedBy = "user")
    var posts: MutableList<Post> = mutableListOf(),

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    var createdAt: LocalDateTime? = null,

    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,

    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean? = false,
)