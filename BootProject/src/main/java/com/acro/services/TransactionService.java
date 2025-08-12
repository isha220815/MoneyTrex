package com.acro.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.acro.entity.Transaction;
import com.acro.entity.Users;
import com.acro.models.TransactionModel;
import com.acro.repositories.TransactionRepository;

@Service
public class TransactionService {

	@Autowired
	private TransactionRepository trepo;
	

	public Transaction save(TransactionModel model) {
		try {
			Transaction tr = new Transaction(model);
			tr.setCreated(LocalDate.now());
			Users userob= (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			tr.setUser(userob);
			
			return trepo.save(tr);		
		}catch(Exception e) {
			return null;
		}
	}


	public Transaction get(int id) {
		try {
			return trepo.findById(id).get();
		}catch(Exception e) {
		return null;
	}
	}


	public List<Transaction> list(Users userob) {
		try {
			return trepo.findByUser(userob);
		}catch(Exception e) {
			return null;
		}
		
	}


	public Transaction update(Transaction tr) {
		return trepo.save(tr);
	}
	
	
	public void del(Transaction tr) {		
		trepo.delete(tr);;
	}
	
	
	
	
	
	
}
