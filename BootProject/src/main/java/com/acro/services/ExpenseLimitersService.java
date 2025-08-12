package com.acro.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.acro.entity.ExpenseLimiters;
import com.acro.entity.Users;
import com.acro.models.ExpenseLimiterModel;
import com.acro.repositories.ExpenseLimitersRepository;

@Service
public class ExpenseLimitersService {

	@Autowired
	private ExpenseLimitersRepository erepo;
	
	public ExpenseLimiters save(ExpenseLimiterModel model) {
		try {
			ExpenseLimiters exp=new ExpenseLimiters(model);
			Users userob=(Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			exp.setUser(userob);
			return erepo.save(exp);
		}
		catch (Exception e) {
			return null;
		}
	}

	public ExpenseLimiters get(int id) {
		try {
			return erepo.findById(id).get();
		}
		catch (Exception e) {
			return null;}
	}

	public ExpenseLimiters update(ExpenseLimiters exp) {
		return erepo.save(exp);
	}

	public void delete(ExpenseLimiters exp) {
		erepo.delete(exp);
		
	}

	
}
