package com.spring_boot.tutorial.student

import com.spring_boot.tutorial.department.DepartmentRepository
import com.spring_boot.tutorial.entity.Student
import jakarta.transaction.Transactional
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class StudentService {

    @Autowired
    lateinit var studentRepository: StudentRepository

    @Autowired
    lateinit var departmentRepository: DepartmentRepository

    fun createStudent(student: CreateStudentRequest): Student {
        return studentRepository.save(mapCreateStudentRequest(student))
    }

    fun getStudent(id: Int): Student {
        return studentRepository.findById(id).get()
    }

    @Transactional
    fun patchStudent(id: Int, request: CreateStudentRequest): Student {
        val student = studentRepository.findById(id)
            .orElseThrow {
                RuntimeException("Student not found with id: $id")
            }

        if (!request.firstName.isNullOrBlank()) {
            student.firstName = request.firstName
        }
        if (!request.lastName.isNullOrBlank()) {
            student.lastName = request.lastName
        }

        if (request.age != null && request.age!! > 0) {
            student.age = request.age
        }
        return studentRepository.save(student)
    }

    fun deleteStudent(id: Int) {
        return studentRepository.deleteById(id)
    }

    fun getAllStudents(): List<Student> {
        return studentRepository.findAll()
    }

    fun getPaginationStudentList(
        pageable: Pageable,
    ): PaginationModel<Student> {
        return toPaginationModel(studentRepository.findAll(pageable))
    }

    fun assignStudentToDepartment(studentId: Int, departmentId: Int): Student {
        val student = studentRepository.findById(studentId)
            .orElseThrow {
                RuntimeException("Student not found with id: $studentId")
            }

        val department = departmentRepository.findById(departmentId)
            .orElseThrow {
                RuntimeException("Department not found with id: $departmentId")
            }

        student.department = department
        return studentRepository.save(student)
    }
}