package studnet.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import orderapp.online.food.order.application.entity.Restaurant;
import studnet.entity.Student;
import studnet.repository.StudentRepository;
import studnet.service.StudentService;
@Service
public class StudentServiceImplementation implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student createStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public List<Student> findAll() {
		List<Student> students=studentRepository.findAll();
		return students;

	}

	@Override
	public Student findById(int id) {
		Optional<Student> optional=studentRepository.findById(id);
		if(optional.isPresent()) {
			Student student=optional.get();
			return student;
		}
		else {
			return null;
		}
	}

	@Override
	public String deleteById(int id) {
		Optional<Student> optional=studentRepository.findById(id);
		if(optional.isPresent()) {
			Student student=optional.get();
			studentRepository.delete(student);
			return "data is deleted";
		}
		return "data is not deleted";
	}
	

	@Override
	public Student updateStudent(Integer id, Student student) {
		Optional<Student> optional=studentRepository.findById(id);
		if(optional.isPresent()) {
			Student std=optional.get();
			std.setCourse(student.getCourse());
			std.setEmail(student.getEmail());
			std.setFirstName(std.getFirstName());
			std.setLastName(std.getLastName());
			std.setMobileNo(std.getMobileNo());
			return studentRepository.save(std);
		}
		return null;
	}

	

}
