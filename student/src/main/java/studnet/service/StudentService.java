package studnet.service;

import java.util.List;

import studnet.entity.Student;

public interface StudentService {

	Student createStudent(Student student);

	List<Student> findAll();

	Student findById(int id);

	String deleteById(int id);

	Student updateStudent(Integer id, Student student);

	

}
