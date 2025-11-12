package com.example.IRCTC.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.IRCTC.repository.UserRepository;

import com.example.IRCTC.model.*;
@Service
public class UserService {

	
	@Autowired
	private UserRepository userRepository;
	
	public User addUser(User user) {
		return userRepository.save(user);
	}
	
	public List<User> findAll(User user){
		return userRepository.findAll() ;
		
	}
	
	public void deleteUser(Long Id,User user) {
		 userRepository.deleteById(Id);
		 
	}
	
	public User findwithId(Long Id) {
		Optional<User> user=userRepository.findById(Id);
		if(user.isPresent()) {
		return user.get();
		}
		else {
		throw new RuntimeException("user not found with the Specific ID:"+Id);
		}
	}
	
	public User updateuser(Long Id,User userDetails) {
		User user=findwithId(Id);
		user.setName(userDetails.getName());
		user.setEmail(userDetails.getEmail());
		user.setPassword(userDetails.getPassword());
		
		return userRepository.save(user);
	}
	
}
