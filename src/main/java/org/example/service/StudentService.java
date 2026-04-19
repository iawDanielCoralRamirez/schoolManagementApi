package org.example.service;

import org.example.dto.EnrollmentDTO;
import org.example.dto.EnrollmentStatusDTO;
import org.example.dto.StudentDTO;
import org.example.entity.EnrollmentTask;
import org.example.entity.School;
import org.example.entity.Student;
import org.example.repository.EnrollmentTaskRepository;
import org.example.repository.SchoolRepository;
import org.example.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;
    private final SchoolRepository schoolRepository;
    private final EnrollmentTaskRepository enrollmentTaskRepository;

    public StudentService(StudentRepository studentRepository,
                          SchoolRepository schoolRepository,
                          EnrollmentTaskRepository enrollmentTaskRepository) {
        this.studentRepository = studentRepository;
        this.schoolRepository = schoolRepository;
        this.enrollmentTaskRepository = enrollmentTaskRepository;
    }

    public StudentDTO createStudent(StudentDTO dto) {
        School school = schoolRepository.findById(dto.getSchoolId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + dto.getSchoolId()
                ));

        Student student = new Student();
        student.setName(dto.getName());
        student.setSchool(school);

        Student savedStudent = studentRepository.save(student);
        return mapToDTO(savedStudent);
    }

    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with id: " + id
                ));
        return mapToDTO(student);
    }

    public Page<StudentDTO> getStudentsBySchool(Long schoolId, Pageable pageable) {
        // Verify school exists
        if (!schoolRepository.existsById(schoolId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "School not found with id: " + schoolId
            );
        }
        return studentRepository.findBySchoolId(schoolId, pageable)
                .map(this::mapToDTO);
    }

    public Page<StudentDTO> searchStudentsBySchool(Long schoolId, String name, Pageable pageable) {
        // Verify school exists
        if (!schoolRepository.existsById(schoolId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "School not found with id: " + schoolId
            );
        }
        return studentRepository.findBySchoolIdAndNameContainingIgnoreCase(schoolId, name, pageable)
                .map(this::mapToDTO);
    }

    public Page<StudentDTO> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with id: " + id
                ));

        School school = schoolRepository.findById(dto.getSchoolId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + dto.getSchoolId()
                ));

        student.setName(dto.getName());
        student.setSchool(school);

        Student updatedStudent = studentRepository.save(student);
        return mapToDTO(updatedStudent);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with id: " + id
                ));
        studentRepository.delete(student);
    }

    public EnrollmentStatusDTO enrollStudent(EnrollmentDTO dto) {
        // Verify student and school exist
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with id: " + dto.getStudentId()
                ));

        School school = schoolRepository.findById(dto.getSchoolId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + dto.getSchoolId()
                ));

        // Create enrollment task
        String enrollmentId = UUID.randomUUID().toString();
        EnrollmentTask task = new EnrollmentTask();
        task.setId(enrollmentId);
        task.setStudentId(dto.getStudentId());
        task.setSchoolId(dto.getSchoolId());
        task.setStatus(EnrollmentTask.EnrollmentStatus.PENDING);
        task.setMessage("Enrollment in progress...");
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        enrollmentTaskRepository.save(task);

        // Start async enrollment process
        performAsyncEnrollment(enrollmentId, dto.getStudentId(), dto.getSchoolId());

        EnrollmentStatusDTO statusDTO = new EnrollmentStatusDTO();
        statusDTO.setEnrollmentId(enrollmentId);
        statusDTO.setStatus("PENDING");
        statusDTO.setMessage("Enrollment process started");
        statusDTO.setFinished(false);
        return statusDTO;
    }

    @Async
    public void performAsyncEnrollment(String enrollmentId, Long studentId, Long schoolId) {
        try {
            // Simulate processing time (random between 3 and 10 seconds)
            long processingTime = 3000 + (long)(Math.random() * 7000);
            Thread.sleep(processingTime);

            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found"));
            School school = schoolRepository.findById(schoolId)
                    .orElseThrow(() -> new RuntimeException("School not found"));

            EnrollmentTask task = enrollmentTaskRepository.findById(enrollmentId)
                    .orElseThrow(() -> new RuntimeException("Enrollment task not found"));

            // Check if school has capacity
            if (!school.canEnrollStudent()) {
                task.setStatus(EnrollmentTask.EnrollmentStatus.FAILED);
                task.setMessage("School has reached maximum capacity (" + school.getCapacity() + " students)");
                task.setUpdatedAt(LocalDateTime.now());
                enrollmentTaskRepository.save(task);
                return;
            }

            // Enroll student
            student.setSchool(school);
            studentRepository.save(student);

            task.setStatus(EnrollmentTask.EnrollmentStatus.SUCCESS);
            task.setMessage("Student successfully enrolled in school: " + school.getName());
            task.setUpdatedAt(LocalDateTime.now());
            enrollmentTaskRepository.save(task);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            EnrollmentTask task = enrollmentTaskRepository.findById(enrollmentId)
                    .orElse(null);
            if (task != null) {
                task.setStatus(EnrollmentTask.EnrollmentStatus.FAILED);
                task.setMessage("Enrollment process was interrupted");
                task.setUpdatedAt(LocalDateTime.now());
                enrollmentTaskRepository.save(task);
            }
        } catch (Exception e) {
            EnrollmentTask task = enrollmentTaskRepository.findById(enrollmentId)
                    .orElse(null);
            if (task != null) {
                task.setStatus(EnrollmentTask.EnrollmentStatus.FAILED);
                task.setMessage("Error during enrollment: " + e.getMessage());
                task.setUpdatedAt(LocalDateTime.now());
                enrollmentTaskRepository.save(task);
            }
        }
    }

    public EnrollmentStatusDTO getEnrollmentStatus(String enrollmentId) {
        EnrollmentTask task = enrollmentTaskRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Enrollment task not found with id: " + enrollmentId
                ));

        EnrollmentStatusDTO statusDTO = new EnrollmentStatusDTO();
        statusDTO.setEnrollmentId(enrollmentId);
        statusDTO.setStatus(task.getStatus().toString());
        statusDTO.setMessage(task.getMessage());
        statusDTO.setFinished(!task.getStatus().equals(EnrollmentTask.EnrollmentStatus.PENDING));
        statusDTO.setSuccessful(task.getStatus().equals(EnrollmentTask.EnrollmentStatus.SUCCESS));

        return statusDTO;
    }

    private StudentDTO mapToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setSchoolId(student.getSchool().getId());
        return dto;
    }
}

