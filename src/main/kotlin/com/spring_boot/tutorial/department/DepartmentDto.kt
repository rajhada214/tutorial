package com.spring_boot.tutorial.department

import com.spring_boot.tutorial.student.StudentSummeryWithoutDepartment
import java.util.Date
import java.time.Instant

class CreateDepartmentDto {
    var name: String? = null
}

class DepartmentSummery(
    var id: Int?,
    var name: String?,
    var students: MutableList<StudentSummeryWithoutDepartment> = mutableListOf(),
    var createdAt: Instant?,
    var updatedAt: Instant?,
    var isDeleted: Boolean = false
)

class DepartmentSummeryWithoutStudent(
    var id: Int?,
    var name: String,
    var createdAt: Instant?,
    var updatedAt: Instant?,
    var isDeleted: Boolean = false
)