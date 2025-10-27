package studnet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import studnet.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{

}
