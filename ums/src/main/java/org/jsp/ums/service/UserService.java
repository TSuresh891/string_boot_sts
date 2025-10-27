package org.jsp.ums.service;

import java.util.List;
import java.util.Optional;

import org.jsp.ums.dao.UserDao;
import org.jsp.ums.entity.User;
import org.jsp.ums.response_structure.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class UserService {
	@Autowired
	UserDao dao;

	public ResponseEntity<?> saveUser(User u) {
		User savedUser=dao.savedUser(u);
		ResponseStructure rs=new ResponseStructure();
		rs.setStatus(201);
		rs.setMessage("User data Successfully");
		rs.setBoby(savedUser);
		return ResponseEntity.status(201).body(rs);
	}

	public ResponseEntity<?> findAll() {
		List<User> users=dao.findAll();
		ResponseStructure rs=new ResponseStructure();
		rs.setStatus(200);
		rs.setMessage("ALl users found successfully");
		rs.setBoby(users);
		
		return ResponseEntity.status(200).body(rs);
	}

	public ResponseEntity<?> findUserById(int id) {
		 Optional<User> optional =dao.findUserById(id);
		
		 if(optional.isPresent()) {
			 User user=optional.get();
			 ResponseStructure rs=new ResponseStructure();
			 rs.setStatus(200);
			 rs.setMessage("User found succesfully");
			 rs.setBoby(user);
          
			 return ResponseEntity.status(200).body(rs);
		 }
		 else {
			 ResponseStructure rs=new ResponseStructure();
			 rs.setStatus(400);
			 rs.setMessage("Invalid user id,anable to find user");
			 rs.setBoby(null);
			 
			return ResponseEntity.status(400).body(rs);
		 }
	}

	public ResponseEntity<?> deleteById(int id) {
	         Optional optional=dao.findUserById(id);
	         if(optional.isPresent()) {
	        	 dao.deleteById(id);
	        	return ResponseEntity.status(200).body(new ResponseStructure(200,"user deletedSuccessfully","User deleted"));
	         }
	         else
	        	 return ResponseEntity.status(400).body(new ResponseStructure(400,"Invalid User Id, Unable to Delete", "User Not Dele"));
	}

    








}
