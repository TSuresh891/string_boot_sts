package org.google.linkedin.repository;

import java.util.List;

import org.google.linkedin.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EducationRepository extends JpaRepository<Education,Integer>{

	@Query("select e from Education e where e.user.id=?1")
	List<Education> findAllEducationById(int uid);

	
}
