package org.jsp.ums.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.ums.entity.User;
import org.jsp.ums.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {
    @Autowired
	UserRepository ur;

	public User savedUser(User u) {
		return ur.save(u);

	}

	public List<User> findAll() {
		
		return ur.findAll();
	}

	public Optional<User> findUserById(int id) {
		
		return ur.findById(id);
	}

	public void deleteById(int id) {
		ur.deleteById(id);
		
	}

	

	

	
	
}
