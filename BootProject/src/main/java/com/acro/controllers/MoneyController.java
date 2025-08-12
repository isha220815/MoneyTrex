package com.acro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.acro.BootProjectApplication;
import com.acro.configs.JWTUtils;
import com.acro.entity.Users;
import com.acro.models.LoginModel;
import com.acro.models.LoginResponseModel;
import com.acro.models.UserModel;
import com.acro.services.UserService;
import com.acro.util.APIResponse;

@CrossOrigin
@RestController
@RequestMapping("/money")
public class MoneyController {

    private final BootProjectApplication bootProjectApplication;
	
	public static APIResponse resp;

	@Autowired
	private UserService userv;
	
	@Autowired
	private JWTUtils jwt;

    MoneyController(BootProjectApplication bootProjectApplication) {
        this.bootProjectApplication = bootProjectApplication;
    }
	
	@PostMapping("/save")
	public ResponseEntity<APIResponse> save(@RequestBody UserModel model){
	   Users ob= userv.saveUser(model);
	   if(ob!=null) {
		   resp=new APIResponse("User added successfully",true,ob);
		   return ResponseEntity.ok(resp);
	   }else {
		   resp=new APIResponse("User could not be added",false,null);
		   return ResponseEntity.ok(resp);
	   }
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<APIResponse> login(@RequestBody LoginModel model){
		System.out.println(model);
		Users ob= userv.checkLogin(model);
		if(ob!=null) {
			String token=jwt.generateToken(ob.getEmail());
			LoginResponseModel logmodel=new LoginResponseModel(ob.getName(),ob.getRole(),token);
			resp=new APIResponse("Welcome to App...",true,logmodel);
			return ResponseEntity.ok(resp);
		}else {
			resp=new APIResponse("Invalid Credentials...",false,null);
			return ResponseEntity.ok(resp);
		}		
	}
	
	@GetMapping("/custlist")
	public ResponseEntity<APIResponse> list(){
		List<Users> list = userv.list();
		resp=new APIResponse("List of Customers",true,list);
		   return ResponseEntity.ok(resp);
	}
	
	@GetMapping("/wrongauth")
	public ResponseEntity<APIResponse> wrongauth(){
		resp=new APIResponse("Unauthorized User",true,null);
		   return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(resp);
	}
	
	
	
}
