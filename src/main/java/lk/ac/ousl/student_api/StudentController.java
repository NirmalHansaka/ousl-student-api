package lk.ac.ousl.student_api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentRepository repository;

	public StudentController(StudentRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Student> getAllStudents() {
		return repository.findAll();
	}

	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody StudentRequest request) {
		Student student = new Student(request.name(), request.email(), request.courseCode());
		Student saved = repository.save(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
}
