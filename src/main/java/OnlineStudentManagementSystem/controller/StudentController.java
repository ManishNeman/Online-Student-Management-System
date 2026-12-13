
package OnlineStudentManagementSystem.controller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import OnlineStudentManagementSystem.model.Student;
import OnlineStudentManagementSystem.repository.StudentRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // Get students with pagination
@GetMapping("/page")
public Page<Student> getStudentsWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return studentRepository.findAll(PageRequest.of(page, size));
}

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Add a student
    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student) {
        System.out.println("Phone received: " + student.getPhone());
System.out.println("Semester received: " + student.getSemester());

        if (studentRepository.existsByEmail(student.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body("Email already exists! Please use another email.");
        }

        return ResponseEntity.ok(studentRepository.save(student));
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id,
            @RequestBody Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Check whether another student already uses this email
        if (studentRepository.existsByEmailAndIdNot(student.getEmail(), id)) {
            return ResponseEntity
                    .badRequest()
                    .body("Email already exists! Please use another email.");
        }

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setPhone(student.getPhone());
        existingStudent.setSemester(student.getSemester());
        return ResponseEntity.ok(studentRepository.save(existingStudent));
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);

        return "Student deleted successfully";
    }
}
