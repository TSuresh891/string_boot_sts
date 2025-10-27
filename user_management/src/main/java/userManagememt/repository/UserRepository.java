package userManagememt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import userManagememt.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
