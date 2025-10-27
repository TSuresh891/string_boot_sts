package userManagememt.service.implementation;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import userManagememt.entity.User;
import userManagememt.repository.UserRepository;
import userManagememt.service.UserService;

@Service
public class UserServiceImplementation implements UserService {
   
	@Autowired
	UserRepository userRepository;
	
	@Override
	public User createUser(User user) {
		
		return userRepository.save(user);
	}

	@Override
	public List<User> getAll() {
	List<User>	users=userRepository.findAll();
		return users;
	}

	@Override
	public User getById(int id) {
	   Optional<User> optional=userRepository.findById(id);
	   if(optional.isPresent()) {
		  User user=optional.get();
		  return user;
	   }
	   else {
		   throw new NoSuchElementException("Id is invalid");
	   }
	}

	@Override
	public User updateById(int id, User user) {
	    User existing=getById(id);
	   existing.setContact(user.getContact());
	   existing.setEmail(user.getEmail());
	   existing.setName(user.getName());
	   existing.setPassword(user.getPassword());
		return userRepository.save(existing);
	}

	@Override
	public void deleteById(int id) {
	   User	existing=getById(id);
	   userRepository.delete(existing);
		
	}

}
