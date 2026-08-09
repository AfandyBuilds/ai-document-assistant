package com.afandy.indoc.document.application;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentUploadService {

	private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
			"application/pdf",
			"application/msword",
			"application/vnd.openxmlformats-officedocument.wordprocessingml.document",
			"text/plain");

	private final DocumentStorage documentStorage;

	public DocumentUploadService(DocumentStorage documentStorage) {
		this.documentStorage = documentStorage;
	}

	public DocumentUploadResult upload(MultipartFile file) {
		validate(file);

		String id = UUID.randomUUID().toString();
		try (InputStream content = file.getInputStream()) {
			documentStorage.store(id, content);
		} catch (IOException exception) {
			throw new DocumentStorageException("Could not read the document", exception);
		}

		return new DocumentUploadResult(
				id,
				safeOriginalFileName(file),
				file.getContentType(),
				file.getSize(),
				"UPLOADED");
	}

	private void validate(MultipartFile file) {
		if (file.isEmpty()) {
			throw new InvalidDocumentException("The uploaded document must not be empty");
		}

		if (!ALLOWED_CONTENT_TYPES.contains(file.getContentType())) {
			throw new InvalidDocumentException(
					"Unsupported document type. Upload a PDF, DOC, DOCX, or TXT file");
		}
	}

	private String safeOriginalFileName(MultipartFile file) {
		String originalFileName = file.getOriginalFilename();
		if (originalFileName == null || originalFileName.isBlank()) {
			return "document";
		}

		String normalized = originalFileName.replace('\\', '/');
		return normalized.substring(normalized.lastIndexOf('/') + 1);
	}
}
