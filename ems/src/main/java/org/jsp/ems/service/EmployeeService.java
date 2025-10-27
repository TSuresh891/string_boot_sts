package org.jsp.ems.service;

import java.util.List;
import java.util.Optional;

import org.jsp.ems.dao.EmployeeDao;
import org.jsp.ems.entity.Employee;
import org.jsp.ems.repository_structure.RepositoryStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao dao;

	public ResponseEntity<?> save(Employee e) {
		Employee savedemp=dao.save(e);
		RepositoryStructure rs=new RepositoryStructure();
		rs.setStatus(200);
		rs.setMessage("emp inserted");
		rs.setObj(savedemp);

		return ResponseEntity.status(200).body(rs);
	}

	public ResponseEntity<?> findAll() {
		List<Employee> l=dao.findAll();
		RepositoryStructure rs=new RepositoryStructure();
		rs.setStatus(200);
		rs.setMessage("emp deatils");
		rs.setObj(l);

		return ResponseEntity.status(200).body(rs);
	}

	public ResponseEntity<?> findById(int id) {
		Optional optional=dao.findById(id);
		if(optional.isPresent()) {
			RepositoryStructure rs=new RepositoryStructure();
			rs.setStatus(200);
			rs.setMessage("data is find");
			rs.setObj(optional);
			return ResponseEntity.status(200).body(rs);
		}
		else {
			RepositoryStructure rs=new RepositoryStructure();
			rs.setStatus(400);
			rs.setMessage("data not find");
			rs.setObj("not found");
			return ResponseEntity.status(400).body(rs);

		}
	}

	public ResponseEntity<?> deleteById(int id) {
		Optional optional=dao.findById(id);
		if(optional.isPresent()) {
			dao.deleteById(id);
			
			
			return ResponseEntity.status(200).body(new RepositoryStructure(200,"data found","data deleted"));

		}
		else {
			return ResponseEntity.status(200).body(new RepositoryStructure(400,"data not found","data not deleted"));

		}
	}


}

