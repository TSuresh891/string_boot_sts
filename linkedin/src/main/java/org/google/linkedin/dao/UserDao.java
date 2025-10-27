package org.google.linkedin.dao;

import java.util.List;
import java.util.Optional;

import org.google.linkedin.entity.User;
import org.google.linkedin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {
	
    @Autowired
    UserRepository ur;

	public User saveUser(User u) {
		return ur.save(u);
	}

	public List<User> findAll() {
		return ur.findAll();
	}

	public Optional<User> findById(int id) {
		// TODO Auto-generated method stub
		return ur.findById(id);
	}

	public List<User> findUserByName(String name) {
		
		return ur.findUserByName(name);
	}

	
}
