package org.google.linkedin.controller;

import org.google.linkedin.entity.User;
import org.google.linkedin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
  @Autowired
  UserService us;
  
  @PostMapping("/users")
  public ResponseEntity<?> saveUser(@RequestBody User u){
	  return us.saveUser(u);
  }
  
  @GetMapping("/users")
  public ResponseEntity<?> findAll(){
	  return us.findAll();
  }
  
  @GetMapping("/users/{id}")
  public ResponseEntity<?> findById(@PathVariable int id){
	  return us.findById(id);
  }
  
  @GetMapping("/users/name/{name}")
  public ResponseEntity<?> findUserByName(@PathVariable String name){
	   return us.findUserByName(name);
  }
  
//  @DeleteMapping("/users/{id}")
//  public ResponseEntity<?> deleteById(@PathVariable int id){
//	  return us.deleteById(id);
//  }
}
