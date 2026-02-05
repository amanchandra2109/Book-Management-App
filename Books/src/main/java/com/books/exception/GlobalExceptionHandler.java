package com.books.exception;

import com.books.dto.ResponseStructure;
import com.books.entity.Books;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {



        @ExceptionHandler(IdNotFoundException.class)
        public ResponseEntity<ResponseStructure<String>> handleIdNotFoundException(IdNotFoundException exception) {
            ResponseStructure<String> response = new ResponseStructure<String>();
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage(exception.getMessage());
            response.setData("Failure");
            return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
        }

        @ExceptionHandler(NoRecordAvailableException.class)
        public ResponseEntity<ResponseStructure<Books>> handleNoRecordAvailableException(NoRecordAvailableException exception) {
            ResponseStructure<Books> response = new ResponseStructure<Books>();
            response.setData(null);
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage(exception.getMessage());
            return new ResponseEntity<ResponseStructure<Books>>(response, HttpStatus.NOT_FOUND);
        }
    }
