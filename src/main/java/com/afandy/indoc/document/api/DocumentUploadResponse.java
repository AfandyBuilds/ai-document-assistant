package com.afandy.indoc.document.api;

import com.afandy.indoc.document.application.DocumentUploadResult;

public record DocumentUploadResponse(
		String id,
		String fileName,
		String contentType,
		long size,
		String status) {

	static DocumentUploadResponse from(DocumentUploadResult result) {
		return new DocumentUploadResponse(
				result.id(),
				result.fileName(),
				result.contentType(),
				result.size(),
				result.status());
	}
}
