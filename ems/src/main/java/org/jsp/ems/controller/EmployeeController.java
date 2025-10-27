package org.jsp.ems.controller;

import org.jsp.ems.entity.Employee;
import org.jsp.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
    @Autowired
	EmployeeService ms;
    
    @PostMapping("/employees")
    public ResponseEntity<?> save(@RequestBody Employee e){
    	return ms.save(e);
    }
    
    @GetMapping("/employees")
    public ResponseEntity<?> findAll(){
    	return ms.findAll();
    }
    @GetMapping("/employees/{id}")
    public ResponseEntity<?> findById(@PathVariable int id){
    	return ms.findById(id);
    }
    @DeleteMapping("/employees/{id}")
    public ResponseEntity<?> deleteById(@PathVariable int id){
    	return ms.deleteById(id);
    }
}
