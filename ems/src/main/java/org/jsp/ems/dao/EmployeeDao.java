package org.jsp.ems.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.ems.entity.Employee;
import org.jsp.ems.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository er;

	public Employee save(Employee e) {
		
		return er.save(e);
	}

	public List<Employee> findAll() {
		
		return er.findAll();
	}

	public Optional findById(int id) {
		
		return er.findById(id);
	}

	public void deleteById(int id) {
		er.deleteById(id);
		
	}

		

}
