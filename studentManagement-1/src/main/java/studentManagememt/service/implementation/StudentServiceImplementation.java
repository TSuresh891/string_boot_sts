package studentManagememt.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studentManagememt.controller.StudentController;
import studentManagememt.entity.Student;
import studentManagememt.repository.StudentRepository;
import studentManagememt.service.StudentService;

@Service
public class StudentServiceImplementation implements StudentService {
	@Autowired
	StudentRepository studentRepository;


	@Override
	public Student createStudent(Student student) {

		return studentRepository.save(student);
	}


	@Override
	public List<Student> findAll() {

		return studentRepository.findAll();
	}


	@Override
	public Student findById(int id) {
		Optional<Student>	opStudent=studentRepository.findById(id);
		while(opStudent.isPresent()) {
			Student student=opStudent.get();
			return student;
		}
		return null;
	}


	@Override
	public Student updateById(int id, Student student) {
		Optional<Student> opStudent= studentRepository.findById(id);
		if(opStudent.isPresent()) {
			Student resStudent=opStudent.get();
			resStudent.setName(student.getName());
			resStudent.setCourse(student.getCourse());
			resStudent.setContact(student.getContact());
			resStudent.setCity(student.getCity());
			
			return studentRepository.save(resStudent);
		}
		else {
			return null;
		}
	}


	@Override
	public void deleteById(int id) {
	   Optional<Student>	optional=studentRepository.findById(id);
	   if(optional.isPresent()) {
		  Student student=optional.get();
		  studentRepository.delete(student);
	   }
		
	}

}
