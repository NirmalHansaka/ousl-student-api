package lk.ac.ousl.student_api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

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
}
