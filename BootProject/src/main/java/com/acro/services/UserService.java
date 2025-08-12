package com.acro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.acro.entity.Users;
import com.acro.models.LoginModel;
import com.acro.models.UserModel;
import com.acro.repositories.UserRepository;

@Service
public class UserService implements UserDetailsService {

	@Autowired
	private UserRepository urepo;
	
	public Users saveUser(UserModel model) {
		try {
		Users ob=new Users(model);
		ob.setRole("ROLE_CUSTOMER");
		Users user=urepo.save(ob);
			return user;
		}catch(Exception e) {
			return null;
		}
	}

	public Users checkLogin(LoginModel model) {		
		Users ob= urepo.findByEmailAndPassword(model.getEmail(), model.getPassword());
		if(ob!=null) 
			return ob;
		else 
			return null;
		}
	
	public List<Users> list(){
	  return urepo.findByRole("ROLE_CUSTOMER");
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users ob= urepo.findByEmail(username);
		if(ob!=null) 
			return ob;
		else 
			return null;
		}
	
		
}
	
	

