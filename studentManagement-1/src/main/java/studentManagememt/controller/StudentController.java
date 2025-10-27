package studentManagememt.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import studentManagememt.dto.ResponseStructure;
import studentManagememt.entity.Student;
import studentManagememt.service.StudentService;

@RequestMapping("/studentMgt/api")
@RestController
public class StudentController {
	@Autowired
	StudentService studentService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> createStudent(
			@RequestBody Student student){
	  Student resStudent=studentService.createStudent(student);
	  
	  ResponseStructure<Student> response=new ResponseStructure<>();
	  response.setData(resStudent);
	  response.setMessage("student is created");
	  response.setStatusCode(HttpStatus.CREATED.value());
	  
	  return new ResponseEntity<>(response,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<ResponseStructure<List<Student>>> findAll(){
	   List<Student> students=studentService.findAll();
	   ResponseStructure<List<Student>> resStudents =new ResponseStructure<>();
	   resStudents.setData(students);
	   resStudents.setMessage("students founded");
	   resStudents.setStatusCode(HttpStatus.OK.value());
	   
	   return new ResponseEntity<>(resStudents,HttpStatus.OK);
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<ResponseStructure<Student>> findById(@PathVariable int id){
	   Student	student=studentService.findById(id);
	   ResponseStructure<Student> resStudent=new ResponseStructure<>();
	   resStudent.setData(student);
	   resStudent.setMessage("Student is found");
	   resStudent.setStatusCode(HttpStatus.OK.value());
	   
	   return new ResponseEntity<>(resStudent,HttpStatus.OK);
	}
	
	@PutMapping("/updateById/{id}")
	public ResponseEntity<ResponseStructure<Student>> updateStudent(
			@PathVariable int id,@RequestBody Student student){
	   Student	upStudent=studentService.updateById(id,student);
	   ResponseStructure<Student> resStudent=new ResponseStructure<>();
	   resStudent.setData(upStudent);
	   resStudent.setMessage("Student updated");
	   resStudent.setStatusCode(HttpStatus.CREATED.value());
	   
	   return new ResponseEntity<ResponseStructure<Student>>(resStudent,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity deleteById(@PathVariable int id){
		studentService.deleteById(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
}
