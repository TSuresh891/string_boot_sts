package orderapp.online.food.order.application.service.implementation;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import orderapp.online.food.order.application.entity.User;
import orderapp.online.food.order.application.repository.UserRepository;
import orderapp.online.food.order.application.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {
	private final UserRepository userRepository;
	
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User getUser(Integer id) {
	   Optional<User> user=userRepository.findById(id);
	   if(user.isPresent()) {
		   return user.get();
	   }
		throw new NoSuchElementException("User with ID: "+id+" does not exist");
	}

	@Override
	public byte[] getImage(Integer id) {
	  User user=getUser(id);
	  byte[] image=user.getImage();
	  if(image==null||image.length==0) {
		  throw new NoSuchElementException("User with Id: "+id+" does not have any image");
	  }
				return image;
	}

	@Cacheable(value="user_value")
	@Override
	public List<User> getAllUser() {
		
		return userRepository.findAll();
	}

	@CachePut(value="user_value",key = "#id")
	@Override
	public User updateUser(User user, Integer id) {
	  User	existing=getUser(id);
	  existing.setContactNumber(user.getContactNumber());
	  existing.setEmail(user.getEmail());
	  existing.setGender(user.getGender());
	  existing.setName(user.getName());
	  existing.setPassword(user.getPassword());
	  return userRepository.save(existing);
		
	}
	@CacheEvict(value="user_value",key = "#id")
	@Override
	public void deleteUser(Integer id) {
		User user=getUser(id);
		userRepository.delete(user);
		
	}
    @CacheEvict(value="user_cache",allEntries=true)
    @Scheduled(fixedRate = 120000)
    public void evictAllCache() {
    	System.out.println("Evicting all entries from 'user_cache' cache");
    }

    @Override
	public String uploadImage(MultipartFile file, Integer id) throws IOException {
	    byte[] image=file.getBytes();
	    User user=getUser(id);
	   user.setImage(image);
	   userRepository.save(user);
		return "Image uploaded";
	}
}
