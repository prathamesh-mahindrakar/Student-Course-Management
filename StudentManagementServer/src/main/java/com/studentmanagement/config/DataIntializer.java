package com.studentmanagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.studentmanagement.model.Users;
import com.studentmanagement.repo.UserRepo;

@Configuration
public class DataIntializer {
	
	@Bean
	CommandLineRunner loadSampleData(UserRepo userRepo, PasswordEncoder passwordEncoder) {
		return args -> {
			if (!userRepo.existsByUsername("Admin")) {
				Users users = new Users();
				users.setUsername("Admin");
				users.setPassword(passwordEncoder.encode("admin@123"));
				users.setActive(true);
				userRepo.save(users);
			}
				
			};
			
	}
	
}
