package com.user.application.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
public class Reader {

	@Id
	private Long id;
	private String readerName;
	private Long issuedBookId;
	private LocalDate issuedDate;

	// no arg constructor
	public Reader() {
		super();
	}

	// all arg constructor
	public Reader(Long id, String readerName, Long issuedBookId, LocalDate issuedDate) {
		this.id = id;
		this.readerName = readerName;
		this.issuedBookId = issuedBookId;
		this.issuedDate = issuedDate;

	}

//	 getters and setters
	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getReaderName() {
		return this.readerName;
	}
	
	public void setReaderName(String readerName) {
		this.readerName = readerName;
	}

	public Long getIssuedBookId() {
		return this.issuedBookId;
	}

	public void setIssuedBookId(Long issuedBookId) {
		this.issuedBookId = issuedBookId;
	}


	public LocalDate getIssuedDate() {
		return this.issuedDate;
	}

	public void setIssuedDate(LocalDate issuedDate) {
		this.issuedDate = issuedDate;
	}

	@Override
	public String toString() {
		return "[" + this.id + " ," + this.readerName + " ," + issuedBookId + " ," + this.issuedDate + "]";
	}

}
