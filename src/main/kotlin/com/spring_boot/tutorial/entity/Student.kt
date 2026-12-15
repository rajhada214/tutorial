package com.spring_boot.tutorial.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.Instant

@Entity
@Table(name = "student_tbl")
class Student(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    var id: Int? = null,
    @Column(name = "first_name")
    var firstName: String? = null,

    @Column(name = "last_name")
    var lastName: String? = null,

    var age: Int? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinTable(name = "student_department_tbl", joinColumns = arrayOf(JoinColumn(name = "student_id")), inverseJoinColumns = arrayOf(JoinColumn(name = "department_id")))
    var department: Department? = null,

    @CreationTimestamp
    @Column(updatable = false)
    var createdAt: Instant? = Instant.now(),

    @UpdateTimestamp
    var updatedAt: Instant? = Instant.now(),

    @Column(name = "is_deleted")
    var isDeleted: Boolean = false
)