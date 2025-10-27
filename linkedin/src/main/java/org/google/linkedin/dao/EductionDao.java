package org.google.linkedin.dao;

import java.util.ArrayList;
import java.util.List;

import org.google.linkedin.entity.Education;
import org.google.linkedin.entity.User;
import org.google.linkedin.repository.EducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EductionDao {
	@Autowired
	EducationRepository er;

	public Education savedUser(Education e) {
		return er.save(e);
	}

	public List<Education> findAll() {
		
		return er.findAll();
	}

	public List<Education> findAllEducationById(int uid) {
		
		return er.findAllEducationById(uid);
	}

	

	

}
