package studentManagememt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import studentManagememt.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}
