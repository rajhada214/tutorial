package com.spring_boot.tutorial.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.util.Date
import kotlin.time.Clock
import java.time.Instant

@Entity
@Table(name = "department")
class Department(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    var id: Int? = null,

    var name: String? = null,

    @OneToMany(mappedBy = "department")
    @JsonIgnore
    var students: MutableList<Student> = mutableListOf(),

    @CreationTimestamp
    @Column(updatable = false)
    var createdAt: Instant? = Instant.now(),

    @UpdateTimestamp
    var updatedAt: Instant? = Instant.now(),

    @Column(name = "is_deleted")
    var isDeleted: Boolean = false
)