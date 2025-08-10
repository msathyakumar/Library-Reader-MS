package com.user.application.service;

import java.util.List;

import com.user.application.entity.Reader;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.user.application.repository.ReaderRepository;

@Service
public class ReaderServiceImpl implements ReaderService {

	@Autowired
	private ReaderRepository readerRepository;

	@Override
	public Reader addReader(Reader reader) {
		return readerRepository.save(reader);
	}

	@Override
	public Reader updateReader(Reader reader) {
		return readerRepository.save(reader);
	}

	@Override
	public Reader getReaderById(Long id) {
	return readerRepository.findById(id).orElse(new Reader());
	}

	@Override
	public List<Reader> getAllReaders() {
		return readerRepository.findAll();
	}

	@Override
	public String deleteReader(Long id) {
		readerRepository.deleteById(id);
		return "transaction updated successfully";
	}

}
