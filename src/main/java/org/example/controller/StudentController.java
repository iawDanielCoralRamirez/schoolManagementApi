package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.example.dto.EnrollmentDTO;
import org.example.dto.EnrollmentStatusDTO;
import org.example.dto.StudentDTO;
import org.example.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@Tag(name = "Students", description = "API for managing students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Create a new student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Student created successfully"),
            @ApiResponse(responseCode = "404", description = "School not found")
    })
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody StudentDTO dto) {
        StudentDTO created = studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    @ApiResponse(responseCode = "404", description = "Student not found")
    public ResponseEntity<StudentDTO> getStudent(
            @Parameter(description = "Student ID") @PathVariable Long id) {
        StudentDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @GetMapping
    @Operation(summary = "Get all students with pagination")
    public ResponseEntity<Page<StudentDTO>> getAllStudents(
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getAllStudents(pageable);
        return ResponseEntity.ok(students);
    }

    @GetMapping("/school/{schoolId}")
    @Operation(summary = "Get all students in a school with pagination")
    @ApiResponse(responseCode = "404", description = "School not found")
    public ResponseEntity<Page<StudentDTO>> getStudentsBySchool(
            @Parameter(description = "School ID") @PathVariable Long schoolId,
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getStudentsBySchool(schoolId, pageable);
        return ResponseEntity.ok(students);
    }

    @GetMapping("/school/{schoolId}/search")
    @Operation(summary = "Search students in a school by name (case-insensitive partial match)")
    @ApiResponse(responseCode = "404", description = "School not found")
    public ResponseEntity<Page<StudentDTO>> searchStudentsBySchool(
            @Parameter(description = "School ID") @PathVariable Long schoolId,
            @Parameter(description = "Search term") @RequestParam String name,
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.searchStudentsBySchool(schoolId, name, pageable);
        return ResponseEntity.ok(students);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student updated successfully"),
            @ApiResponse(responseCode = "404", description = "Student or school not found")
    })
    public ResponseEntity<StudentDTO> updateStudent(
            @Parameter(description = "Student ID") @PathVariable Long id,
            @Valid @RequestBody StudentDTO dto) {
        StudentDTO updated = studentService.updateStudent(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Student deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<Void> deleteStudent(
            @Parameter(description = "Student ID") @PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/enroll")
    @Operation(summary = "Enroll a student into a school (asynchronous)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Enrollment process started"),
            @ApiResponse(responseCode = "404", description = "Student or school not found")
    })
    public ResponseEntity<EnrollmentStatusDTO> enrollStudent(@Valid @RequestBody EnrollmentDTO dto) {
        EnrollmentStatusDTO status = studentService.enrollStudent(dto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(status);
    }

    @GetMapping("/enrollment/{enrollmentId}/status")
    @Operation(summary = "Get the status of an asynchronous enrollment process")
    @ApiResponse(responseCode = "404", description = "Enrollment task not found")
    public ResponseEntity<EnrollmentStatusDTO> getEnrollmentStatus(
            @Parameter(description = "Enrollment ID") @PathVariable String enrollmentId) {
        EnrollmentStatusDTO status = studentService.getEnrollmentStatus(enrollmentId);
        return ResponseEntity.ok(status);
    }
}


