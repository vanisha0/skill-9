package com.demo.handler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.demo.exception.InvalidInputException;
import com.demo.exception.StudentNotFoundException;
import com.demo.model.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	// 404 - student not found
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex) {
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				ex.getMessage(),
				HttpStatus.NOT_FOUND.value()
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	// 400 - invalid input like negative ID
	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException ex) {
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				ex.getMessage(),
				HttpStatus.BAD_REQUEST.value()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	// 400 - type mismatch e.g. /student/abc
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
		String msg = "Invalid value '" + ex.getValue()
				+ "' for parameter '" + ex.getName()
				+ "'. Expected type: " + ex.getRequiredType().getSimpleName();
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				msg,
				HttpStatus.BAD_REQUEST.value()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	// 500 - any unexpected exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				"Something went wrong: " + ex.getMessage(),
				HttpStatus.INTERNAL_SERVER_ERROR.value()
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
