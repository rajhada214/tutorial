package com.spring_boot.tutorial.department

import com.spring_boot.tutorial.entity.Department
import com.spring_boot.tutorial.student.StudentSummeryWithoutDepartment
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class DepartmentService {

    @Autowired
    lateinit var departmentRepository: DepartmentRepository

    fun findAll(): List<Department> = departmentRepository.findAll()

    fun save(department: CreateDepartmentDto): Department {
        return departmentRepository.save(Department(
          name = department.name,
        ))
    }

    fun delete(id: Int) {
        val department = departmentRepository.findById(id).orElseThrow { RuntimeException("Department not found") }
//        departmentRepository.save(department.)
    }

    fun getDepartmentWithStudent(): List<DepartmentSummery> {
        val response = departmentRepository.getAllDepartmentsWithStudents()
        return response.map {
            DepartmentSummery(
                id = it.id,
                name = it.name,
                createdAt = it.createdAt,
                updatedAt = it.updatedAt,
                isDeleted = it.isDeleted,
                students = it.students.map { student ->
                    StudentSummeryWithoutDepartment(
                        id = student.id,
                        firstName = student.firstName,
                        lastName = student.lastName,
                        age = student.age,
                        departmentId = student.department?.id,
                        createdAt = student.createdAt,
                        updatedAt = student.updatedAt,
                        isDeleted = student.isDeleted,
                    )
                }.toMutableList(),
            )
        }
    }
}