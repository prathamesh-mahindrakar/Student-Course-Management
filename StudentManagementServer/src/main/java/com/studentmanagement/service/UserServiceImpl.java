package com.studentmanagement.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.studentmanagement.model.Users;
import com.studentmanagement.repo.UserRepo;

@Service
public class UserServiceImpl implements UserDetailsService{

	@Autowired
	private UserRepo userRepo;
	




	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Users users = userRepo.findByUsername(username)
		.orElseThrow(()-> new UsernameNotFoundException("Invalid Username"));
		
		return User.withUsername(username)
				.password(users.getPassword())
				.disabled(!users.isActive())
				.build();
	}

}
