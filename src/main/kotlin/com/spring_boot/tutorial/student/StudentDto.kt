package com.spring_boot.tutorial.student

import com.spring_boot.tutorial.entity.Department
import com.spring_boot.tutorial.entity.Student
import jakarta.persistence.Column
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.util.Date
import java.time.Instant


data class CreateStudentRequest(
    var firstName: String?,
    var lastName: String?,
    var age: Int?,
    var gender: String? = "UNKNOWN",
)

data class PaginationModel<T: Any>(
    var total: Int = 0,
    var count: Int = 0,
    var hasMany: Boolean = false,
    var list: List<T> = emptyList(),
)

data class StudentSummery(
    var id: Int = 0,
    var firstName: String?,
    var lastName: String?,
    var age: Int?,
    var gender: String? = "UNKNOWN",
    var department: Department?,
    var createdAt: Instant?,
    var updatedAt: Instant?,
    var isDeleted: Boolean = false
)

data class StudentSummeryWithoutDepartment(
    var id: Int? = 0,
    var firstName: String?,
    var lastName: String?,
    var age: Int?,
    var gender: String? = "UNKNOWN",
    var departmentId: Int?,
    var createdAt: Instant?,
    var updatedAt: Instant?,
    var isDeleted: Boolean = false
)