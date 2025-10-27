package org.google.linkedin.service;

import java.util.List;
import java.util.Optional;

import org.google.linkedin.dao.UserDao;
import org.google.linkedin.entity.User;
import org.google.linkedin.response_structure.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserDao dao;

	public ResponseEntity<?> saveUser(User u) {
		User savedUser=dao.saveUser(u);
		ResponseStructure rs=new ResponseStructure(201,"user saved Successfully",savedUser);
		
		return ResponseEntity.status(201).body(rs);
	}

	public ResponseEntity<?> findAll() {
		List<User> list=dao.findAll();
		
		ResponseStructure rs=new ResponseStructure(200,"user data diaplayed",list);
		return ResponseEntity.status(200).body(rs);
	}

	public ResponseEntity<?> findById(int id) {
		Optional<User> optional=dao.findById(id);
		if(optional.isPresent()) {
			User u=optional.get();
			ResponseStructure rs=new ResponseStructure(200,"user data diaplayed",optional);
			return ResponseEntity.status(200).body(rs);
		}
		else {
			ResponseStructure rs=new ResponseStructure(400,"invalid id","data not found");
			return ResponseEntity.status(400).body(rs);
		}
	}
	public ResponseEntity<?> findUserByName(String name) {
		List<User> ul=dao.findUserByName(name);
		ResponseStructure rs = new ResponseStructure(200,"All user by name",ul);
		return ResponseEntity.status(200).body(rs);
	}

	
}
