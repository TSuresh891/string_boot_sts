package studentManagememt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import studentManagememt.entity.Student;


public interface StudentService {

	Student createStudent(Student student);

	List<Student> findAll();

	Student findById(int id);

	Student updateById(int id, Student student);

	void deleteById(int id);

	

	

	


}
