package com.afandy.indoc.document.infrastructure.storage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import com.afandy.indoc.document.application.DocumentStorage;
import com.afandy.indoc.document.application.DocumentStorageException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileSystemDocumentStorage implements DocumentStorage {

	private final Path storageDirectory;

	public FileSystemDocumentStorage(
			@Value("${app.document-storage.directory:uploads}") String storageDirectory) {
		this.storageDirectory = Path.of(storageDirectory).toAbsolutePath().normalize();
	}

	@Override
	public void store(String documentId, InputStream content) {
		Path destination = storageDirectory.resolve(documentId).normalize();

		try {
			Files.createDirectories(storageDirectory);
			Files.copy(content, destination, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException exception) {
			throw new DocumentStorageException("Could not store the document", exception);
		}
	}
}
