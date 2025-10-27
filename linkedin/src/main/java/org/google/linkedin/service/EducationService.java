package org.google.linkedin.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.google.linkedin.dao.EductionDao;
import org.google.linkedin.dao.UserDao;
import org.google.linkedin.entity.Education;
import org.google.linkedin.entity.User;
import org.google.linkedin.response_structure.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EducationService {
	@Autowired
	EductionDao edao;
	@Autowired
	UserDao udao;

	public ResponseEntity<?> saveEducation(Education e, int id) {
		Optional<User> optional =udao.findById(id);
		if(optional.isPresent()) {
			User u=optional.get();
			e.setUser(u);
			Education savedUser=edao.savedUser(e);
			ResponseStructure rs=new ResponseStructure(201,"Education saved successfully "+u.getName(),savedUser);
			return ResponseEntity.status(201).body(rs);
		}
		else {
			ResponseStructure rs=new ResponseStructure(400,"Invalid Eduction id to save education ","Education not saved");
			return ResponseEntity.status(400).body(rs);	
		}
	}

	public ResponseEntity<?> findAll() {
		List<Education> list=edao.findAll();
		ResponseStructure rs=new ResponseStructure(200,"Education details found",list);
		return ResponseEntity.status(201).body(rs);	
	}
	public ResponseEntity<?> findAllById(int uid) {
		List<Education> el=edao.findAllEducationById(uid);
		ResponseStructure rs = new ResponseStructure(200,"all education of the user found successfully ",el);
		return ResponseEntity.status(200).body(rs);
	}


}
