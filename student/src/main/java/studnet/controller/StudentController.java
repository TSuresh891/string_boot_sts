package studnet.controller;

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

import orderapp.online.food.order.application.entity.Restaurant;
import studnet.dto.ResponseStructure;
import studnet.entity.Student;
import studnet.service.StudentService;
@RequestMapping("/student/api")
@RestController
public class StudentController {
	@Autowired
	StudentService studentService;
	   
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> createStudent(@RequestBody Student student){
		   Student stundent=studentService.createStudent(student);
		   ResponseStructure<Student> apiResponse=new ResponseStructure<>();
	      apiResponse.setData(stundent);
	      apiResponse.setMessage("Student is created");
	      apiResponse.setStatusCode(HttpStatus.CREATED.value());
	      return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<List<Student>>> findAll(){
	   List<Student> students=studentService.findAll();
	   ResponseStructure<List<Student>> apiResponse=new ResponseStructure<>();
	   apiResponse.setData(students);
	   apiResponse.setMessage("students found");
	   apiResponse.setStatusCode(HttpStatus.OK.value());
	  
	   return new ResponseEntity<>(apiResponse,HttpStatus.OK);  
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseStructure<Student>> findById(@PathVariable int id){
   Student	student=studentService.findById(id);
   ResponseStructure<Student> apiResponse=new ResponseStructure<>();
   apiResponse.setData(student);
   apiResponse.setMessage("Student is found");
   apiResponse.setStatusCode(HttpStatus.OK.value());
   return new ResponseEntity<>(apiResponse,HttpStatus.OK);  
   
	}
	
	@DeleteMapping("/deleteById/{id}")
	public String deleteById(@PathVariable int id){
		studentService.deleteById(id);
		return "Data is deleted";
		
	}
	@PutMapping("/updateStudent/{id}")
	public ResponseEntity<ResponseStructure<Student>> updateReEntity(@PathVariable Integer id,@RequestBody Student student){
		Student updated=studentService.updateStudent(id, student);
		ResponseStructure<Student> apiResponse =new ResponseStructure<>();
		apiResponse.setData(updated);
		apiResponse.setMessage("Student Object Updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	
}
