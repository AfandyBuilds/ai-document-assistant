package com.afandy.indoc.document.application;

import java.io.InputStream;

public interface DocumentStorage {

	void store(String documentId, InputStream content);
}
