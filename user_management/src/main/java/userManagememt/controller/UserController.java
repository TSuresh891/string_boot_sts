package userManagememt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import userManagememt.dto.ResponseStructure;
import userManagememt.entity.User;
import userManagememt.service.UserService;

@RequestMapping("/userdemo/api")
@RestController
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<User>> createUser(@RequestBody User user){
		User resUser=userService.createUser(user);
		ResponseStructure<User> response=new ResponseStructure<>();
		response.setData(resUser);
		response.setMessage("User is created");
		response.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}

	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<List<User>>> getAll(){
		List<User> resUsers=userService.getAll();
		ResponseStructure<List<User>> responseApi=new ResponseStructure<>();
		responseApi.setData(resUsers);
		responseApi.setMessage("All users found");
		responseApi.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseApi,HttpStatus.OK);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseStructure<User>> getById(@PathVariable int id){
		User	user=userService.getById(id);
		ResponseStructure<User> responseApi=new ResponseStructure<>();
		responseApi.setData(user);
		responseApi.setMessage("user is found");
		responseApi.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseApi,HttpStatus.OK);
	}
	
	@PutMapping("/updateById/{id}")
	public ResponseEntity<ResponseStructure<User>> updateById(@PathVariable int id,
			@RequestBody User user){
	   User	updatedUser=userService.updateById(id,user);
	   
	   ResponseStructure<User> responseApi=new ResponseStructure<>();
	   responseApi.setData(updatedUser);
	   responseApi.setMessage("user is updated");
	   responseApi.setStatusCode(HttpStatus.OK.value());
	   
	   return new ResponseEntity<>(responseApi,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<ResponseStructure<User>> deleteById(@PathVariable int id){
		userService.deleteById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
