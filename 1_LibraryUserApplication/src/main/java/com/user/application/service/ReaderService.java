package com.user.application.service;

import com.user.application.entity.Reader;
import java.util.List;

public interface ReaderService {

	Reader addReader(Reader reader);

	Reader updateReader(Reader reader);

	Reader getReaderById(Long id);

	List<Reader> getAllReaders();

	String deleteReader(Long id);

}
