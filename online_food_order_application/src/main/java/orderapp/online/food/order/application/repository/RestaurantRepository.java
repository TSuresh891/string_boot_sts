 package orderapp.online.food.order.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import orderapp.online.food.order.application.entity.Food;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant,Integer> {
	
    @Query("select r.food from Restaurant r where r.id =:restaurantId")
	List<Food> findFoodByRestaurantId(@Param(value = "restaurantId")  int id);
    
    @Query("select r.orders from Restaurant r where r.id=:restaurantId")
    List<Order> findOrderByRestaurantId(@Param(value = "restaurantId")  int id);
}
