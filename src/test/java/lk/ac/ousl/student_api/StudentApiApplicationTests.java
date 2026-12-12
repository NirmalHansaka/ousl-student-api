package lk.ac.ousl.student_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class StudentApiApplicationTests {

	@Test
	void studentGettersAndSettersWork() {
		Student student = new Student();
		student.setId(1L);
		student.setName("Nirmal Perera");
		student.setEmail("nirmal@ousl.lk");
		student.setCourseCode("EEI6369");

		assertEquals(1L, student.getId());
		assertEquals("Nirmal Perera", student.getName());
		assertEquals("nirmal@ousl.lk", student.getEmail());
		assertEquals("EEI6369", student.getCourseCode());
	}

	@Test
	void studentParameterizedConstructorSetsFields() {
		Student student = new Student("Kasun Silva", "kasun@ousl.lk", "EEI6369");

		assertEquals("Kasun Silva", student.getName());
		assertEquals("kasun@ousl.lk", student.getEmail());
		assertEquals("EEI6369", student.getCourseCode());
	}

	@Test
	void getAllStudentsReturnsRepositoryList() {
		StudentRepository repository = mock(StudentRepository.class);
		Student s1 = new Student("Nirmal Perera", "nirmal@ousl.lk", "EEI6369");
		Student s2 = new Student("Kasun Silva", "kasun@ousl.lk", "EEI6369");
		when(repository.findAll()).thenReturn(List.of(s1, s2));

		StudentController controller = new StudentController(repository);
		List<Student> result = controller.getAllStudents();

		assertEquals(2, result.size());
		assertEquals("Nirmal Perera", result.get(0).getName());
		assertEquals("Kasun Silva", result.get(1).getName());
		verify(repository).findAll();
	}

	@Test
	void createStudentSavesAndReturnsCreated() {
		StudentRepository repository = mock(StudentRepository.class);
		StudentRequest request = new StudentRequest("Nirmal Perera", "nirmal@ousl.lk", "EEI6369");
		Student saved = new Student(request.name(), request.email(), request.courseCode());
		saved.setId(1L);
		when(repository.save(any(Student.class))).thenReturn(saved);

		StudentController controller = new StudentController(repository);
		ResponseEntity<Student> response = controller.createStudent(request);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertNotNull(response.getBody());
		assertEquals(1L, response.getBody().getId());
		assertEquals("Nirmal Perera", response.getBody().getName());
		assertEquals("nirmal@ousl.lk", response.getBody().getEmail());
		assertEquals("EEI6369", response.getBody().getCourseCode());
		verify(repository).save(any(Student.class));
	}
}
