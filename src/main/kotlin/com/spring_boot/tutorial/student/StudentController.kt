package com.spring_boot.tutorial.student

import com.spring_boot.tutorial.entity.Student
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import tools.jackson.databind.JsonNode

@RestController
@RequestMapping("/student")
class StudentController {

    @Autowired
    lateinit var studentService: StudentService

    @PostMapping
    fun create(@RequestBody student: CreateStudentRequest): Student {
        println(student)
        return studentService.createStudent(student)
    }

    @GetMapping("/{student_id}")
    fun getStudent(@PathVariable("student_id") studentId: Int): Student {
        println(studentId)
        return studentService.getStudent(studentId)
    }

    @DeleteMapping
    fun removeStudent(@RequestParam("student_id") id: Int) {
        println(id)
        return studentService.deleteStudent(id)
    }

    @GetMapping("/all")
    fun getAllStudents(): List<Student> {
        return studentService.getAllStudents()
    }

    @PatchMapping("/{id}")
    fun updateStudent(@PathVariable("id") id: Int, @RequestBody request: CreateStudentRequest): Student {
        return studentService.patchStudent(id, request)
    }

    @GetMapping("/pagination-all")
    fun getAllStudentsPage(
        @RequestParam("page") page: Int, @RequestParam("limit") limit: Int
    ): PaginationModel<Student> {
        return studentService.getPaginationStudentList(pageable = PageRequest.of(page, limit))
    }

    @PatchMapping("{student_id}/assign-department")
    fun assignDepartment(
        @PathVariable("student_id") studentId: Int,
        @RequestParam("department_id") departmentId: Int
    ): Student {
        println(studentId)
        println(departmentId)
        return studentService.assignStudentToDepartment(studentId, departmentId)
    }
}