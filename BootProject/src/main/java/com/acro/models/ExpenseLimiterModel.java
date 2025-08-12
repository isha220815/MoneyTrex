package com.acro.models;

public class ExpenseLimiterModel {

	private String title;
	private Integer limits;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Integer getLimits() {
		return limits;
	}
	public void setLimits(Integer limits) {
		this.limits = limits;
	}
	@Override
	public String toString() {
		return "ExpenseLimiterModel [title=" + title + ", limits=" + limits + "]";
	}
	public ExpenseLimiterModel(String title, Integer limits) {
		super();
		this.title = title;
		this.limits = limits;
	}
	public ExpenseLimiterModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	
}
