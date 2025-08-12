package com.acro.models;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class TransactionModel {

	
	private String title;
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate entrydate;
	private String type;
	private Float amount;
	private String description;
	public TransactionModel(String title, LocalDate entrydate, String type, Float amount, String description) {
		super();
		this.title = title;
		this.entrydate = entrydate;
		this.type = type;
		this.amount = amount;
		this.description = description;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public LocalDate getEntrydate() {
		return entrydate;
	}
	public void setEntrydate(LocalDate entrydate) {
		this.entrydate = entrydate;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Float getAmount() {
		return amount;
	}
	public void setAmount(Float amount) {
		this.amount = amount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public TransactionModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "TransactionModel [title=" + title + ", entrydate=" + entrydate + ", type=" + type + ", amount=" + amount
				+ ", description=" + description + "]";
	}
	
	
}
