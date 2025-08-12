package com.acro.entity;

import com.acro.models.ExpenseLimiterModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class ExpenseLimiters {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer limiterid;
	@Column(nullable=false)
	private String title;
	private Integer limits;
	@OneToOne
	@JoinColumn(name="customerid")
	private Users user;
	
	public ExpenseLimiters(Integer limiterid, String title, Integer limits, Users user) {
		super();
		this.limiterid = limiterid;
		this.title = title;
		this.limits = limits;
		this.user = user;
	}
	public ExpenseLimiters(String title, Integer limits, Users user) {
		super();
		this.title = title;
		this.limits = limits;
		this.user = user;
	}
	public Integer getLimiterid() {
		return limiterid;
	}
	public void setLimiterid(Integer limiterid) {
		this.limiterid = limiterid;
	}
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
	public Users getUser() {
		return user;
	}
	public void setUser(Users user) {
		this.user = user;
	}
	public ExpenseLimiters() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ExpenseLimiters(ExpenseLimiterModel model) {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "ExpenseLimiters [limiterid=" + limiterid + ", title=" + title + ", limits=" + limits + ", user=" + user
				+ "]";
	}

	
	
	
}
