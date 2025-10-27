package orderapp.online.food.order.application.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import orderapp.online.food.order.application.entity.Food;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.Restaurant;

public interface RestaurantService {

	Restaurant createRestaurant(Restaurant restaurant);
	
	Restaurant getById(Integer id);
	
	//List<Restaurant> findAllRestaurants();
	
	Page getAllRestaurants(int pageNum,int pageSize,String sortBy);
	
	Restaurant updateRestaurant(int id,Restaurant updatedRestaurant);
	
	void deleteRestaurant(Integer id);
	
	Restaurant assignFood(Integer reataurantId,Set<Integer> food);
	
	List<Food> findFoodByRestaurantId(Integer id);
	
	List<Order> findOrderByRestaurantId(Integer id);
}
