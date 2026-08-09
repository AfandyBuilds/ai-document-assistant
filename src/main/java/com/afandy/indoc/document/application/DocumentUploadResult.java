package com.afandy.indoc.document.application;

public record DocumentUploadResult(
		String id,
		String fileName,
		String contentType,
		long size,
		String status) {
}
