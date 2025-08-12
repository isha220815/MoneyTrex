package com.acro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acro.entity.ExpenseLimiters;
import com.acro.entity.Transaction;
import com.acro.entity.Users;
import com.acro.models.ExpenseLimiterModel;
import com.acro.models.TransactionModel;
import com.acro.services.ExpenseLimitersService;
import com.acro.services.TransactionService;
import com.acro.util.APIResponse;

@CrossOrigin
@RestController
@RequestMapping("/auth/cust")
public class CustomerController {
	
	@Autowired
	private TransactionService tserv;
	
	@Autowired
	private ExpenseLimitersService exserv;

	
	@GetMapping("/home")
	public String home() {
		return "Welcome to Customer Page";
	}
	
	@PostMapping("/savetrans")
	public ResponseEntity<APIResponse> save(@RequestBody TransactionModel model){
	   Transaction tr = tserv.save(model);
	   if(tr!=null) {
		   return ResponseEntity.ok(new APIResponse("Transaction Saved",true,tr));
	   }else
		   return ResponseEntity.ok(new APIResponse("Transaction Could not be Saved",true,null));
		
	}
	
	@GetMapping("/gettrans/{id}")
	public ResponseEntity<APIResponse> get(@PathVariable("id") int id){
		   Transaction tr = tserv.get(id);
		   if(tr!=null) {
			   return ResponseEntity.ok(new APIResponse("Transaction Found",true,tr));
		   }else
			   return ResponseEntity.ok(new APIResponse("Transaction Not Found",true,null));			
		}
	
	@GetMapping("/translist")
	public ResponseEntity<APIResponse> list(){
		Users userob=(Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		   List<Transaction> tr = tserv.list(userob);
		   if(tr!=null) {
			   return ResponseEntity.ok(new APIResponse("Transaction List",true,tr));
		   }else
			   return ResponseEntity.ok(new APIResponse("Transaction List Not Found",true,null));
			
		}
	

	@PutMapping("/updtrans/{id}")
	public ResponseEntity<APIResponse> save(@PathVariable("id") int id,  @RequestBody TransactionModel model){
	   Transaction tr = tserv.get(id);
	   
	   if(tr!=null) {
		   tr.update(model);
		   tr= tserv.update(tr);
		   return ResponseEntity.ok(new APIResponse("Transaction Updated",true,tr));
	   }else
		   return ResponseEntity.ok(new APIResponse("Transaction Could not be Updated",true,null));
		
	}
	
	@DeleteMapping("/deltrans/{id}")
	public ResponseEntity<APIResponse> delete(@PathVariable("id") int id){
		   Transaction tr = tserv.get(id);
		   if(tr!=null) {
			   tserv.del(tr);
			   return ResponseEntity.ok(new APIResponse("Transaction Deleted",true,null));
		   }else
			   return ResponseEntity.ok(new APIResponse("Transaction Could not be Deleted",true,null));
			
		}
		
	@PostMapping("/savelimit")
	public ResponseEntity<APIResponse> saveLimit(@RequestBody ExpenseLimiterModel model){
		ExpenseLimiters exp=exserv.save(model);
		if(exp!=null)
			return ResponseEntity.ok(new APIResponse("Expense limit Saved...", true, exp));
		else
			return ResponseEntity.ok(new APIResponse("Expense Limit Could not be Saved...", false, null));
	}
	
	@GetMapping("/getlimit/{id}")
	public ResponseEntity<APIResponse> getlimit(@PathVariable("id") int id){
		ExpenseLimiters exp= exserv.get(id);
		if(exp!=null)
			return ResponseEntity.ok(new APIResponse("Transacation found..", true, exp));
		else
			return ResponseEntity.ok(new APIResponse("Transacation not found...", false, null));
	}

	@PutMapping("/upd/{id}/{limit}")
	public ResponseEntity<APIResponse> update(@PathVariable("id") int id,@PathVariable("limit") int limit){
		ExpenseLimiters exp= exserv.get(id);
		if(exp!=null) {
			exp.setLimits(limit);
			exp=exserv.update(exp);
			return ResponseEntity.ok(new APIResponse("Expense updated..", true, exp));
		}
		else
			return ResponseEntity.ok(new APIResponse("Expense could not be update...", false, null));
	}
	
	@DeleteMapping("/dellimit/{id}")
	public ResponseEntity<APIResponse> deleteLimit(@PathVariable("id") int id){
		ExpenseLimiters exp= exserv.get(id);
		if(exp!=null) {
			exserv.delete(exp);
			return ResponseEntity.ok(new APIResponse("Limit is removed..", true,null));
		}
		else
			return ResponseEntity.ok(new APIResponse("Limit could not be remove...", false,null));
	}

	
	
}
