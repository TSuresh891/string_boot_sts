package orderapp.online.food.order.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.online.food.order.application.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
