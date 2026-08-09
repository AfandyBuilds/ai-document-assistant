package com.afandy.indoc.document.api;

import java.net.URI;

import com.afandy.indoc.document.application.DocumentUploadResult;
import com.afandy.indoc.document.application.DocumentUploadService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {

	private final DocumentUploadService documentUploadService;

	public DocumentController(DocumentUploadService documentUploadService) {
		this.documentUploadService = documentUploadService;
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<DocumentUploadResponse> upload(
			@RequestPart("file") MultipartFile file) {
		DocumentUploadResult result = documentUploadService.upload(file);
		DocumentUploadResponse response = DocumentUploadResponse.from(result);
		URI location = URI.create("/api/v1/documents/" + result.id());

		return ResponseEntity.created(location).body(response);
	}
}
