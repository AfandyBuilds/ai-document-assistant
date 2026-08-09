package com.afandy.indoc.document.api;

import java.net.URI;

import com.afandy.indoc.document.application.DocumentStorageException;
import com.afandy.indoc.document.application.InvalidDocumentException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@RestControllerAdvice
public class DocumentExceptionHandler {

	@ExceptionHandler(InvalidDocumentException.class)
	ProblemDetail handleInvalidDocument(InvalidDocumentException exception) {
		return problem(HttpStatus.BAD_REQUEST, "Invalid document", exception.getMessage());
	}

	@ExceptionHandler(MaxUploadSizeExceededException.class)
	ProblemDetail handleMaxUploadSizeExceeded() {
		return problem(
				HttpStatus.CONTENT_TOO_LARGE,
				"Document too large",
				"The document exceeds the configured upload limit");
	}

	@ExceptionHandler(DocumentStorageException.class)
	ProblemDetail handleStorageFailure() {
		return problem(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"Document storage failed",
				"The document could not be stored");
	}

	private ProblemDetail problem(HttpStatus status, String title, String detail) {
		ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
		problem.setTitle(title);
		problem.setType(URI.create("about:blank"));
		return problem;
	}
}
