package com.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.exception.InvalidInputException;
import com.demo.exception.StudentNotFoundException;
import com.demo.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

	// in-memory student data
	private static Map<Integer, Student> studentDB = new HashMap<>();

	static {
		studentDB.put(1, new Student(1, "Ravi Kumar",   "CSE", 88.5));
		studentDB.put(2, new Student(2, "Priya Sharma", "ECE", 91.0));
		studentDB.put(3, new Student(3, "Arjun Mehta",  "MBA", 76.3));
	}

	// GET /student/{id}
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id) {

		if (id <= 0) {
			throw new InvalidInputException(
					"Student ID must be a positive number. You entered: " + id);
		}

		Student student = studentDB.get(id);

		if (student == null) {
			throw new StudentNotFoundException(
					"No student found with ID: " + id);
		}

		return ResponseEntity.ok(student);
	}

	// GET /student/search?name=Ravi Kumar
	@GetMapping("/search")
	public ResponseEntity<Student> searchByName(@RequestParam String name) {

		if (name == null || name.trim().isEmpty()) {
			throw new InvalidInputException("Name parameter cannot be blank.");
		}

		for (Student s : studentDB.values()) {
			if (s.getName().equalsIgnoreCase(name.trim())) {
				return ResponseEntity.ok(s);
			}
		}

		throw new StudentNotFoundException("No student found with name: " + name);
	}
}
