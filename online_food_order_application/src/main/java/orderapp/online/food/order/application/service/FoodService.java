package orderapp.online.food.order.application.service;

import org.springframework.data.domain.Page;

import orderapp.online.food.order.application.entity.Food;

public interface FoodService  {
	
	Food createFood(Food food);
	
	Food getFoodById(Integer id);
	
	Page<Food> getAllFood(int pageNum,int pageSize);

	Food updateFoodById(Food food, Integer id);

	void deleteById(Integer id);
	
	

}
