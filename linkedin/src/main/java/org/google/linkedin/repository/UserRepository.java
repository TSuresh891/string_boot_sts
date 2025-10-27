package org.google.linkedin.repository;

import java.util.List;

import org.google.linkedin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User,Integer> {

	@Query("Select User u where u.name=?1")
	List<User> findUserByName(String name);

	//	@Query("delete from User u where u.name=?1")
	//	List<User> findUserByName(String name);
	//     
}
