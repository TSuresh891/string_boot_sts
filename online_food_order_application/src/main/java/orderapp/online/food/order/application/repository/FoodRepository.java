package orderapp.online.food.order.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.online.food.order.application.entity.Food;

public interface FoodRepository extends JpaRepository<Food,Integer>{

}
