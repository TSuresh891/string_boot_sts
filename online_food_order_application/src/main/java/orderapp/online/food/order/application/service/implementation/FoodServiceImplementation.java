package orderapp.online.food.order.application.service.implementation;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import orderapp.online.food.order.application.entity.Food;
import orderapp.online.food.order.application.entity.Restaurant;
import orderapp.online.food.order.application.repository.FoodRepository;
import orderapp.online.food.order.application.repository.RestaurantRepository;
import orderapp.online.food.order.application.service.FoodService;

@Service
public class FoodServiceImplementation implements FoodService {

	private final RestaurantRepository restaurantRepository;
	@Autowired
	private FoodRepository foodRepository;

	FoodServiceImplementation(RestaurantRepository restaurantRepository) {
		this.restaurantRepository = restaurantRepository;
	}

	@Override
	public Food createFood(Food food) {

		return foodRepository.save(food);
	}

	@Override
	public Food getFoodById(Integer id) {
		Optional<Food> optional=foodRepository.findById(id);
		if(optional.isPresent()) {
			Food food=optional.get();
			return food;
		}
		else {
			throw new NoSuchElementException("food with"+id+" not found");
		}
	}

	@Override
	public Page<Food> getAllFood(int pageNum, int pageSize) {
		Pageable pageable=PageRequest.of(pageNum, pageSize);
		return foodRepository.findAll(pageable);
	}

	@Override
	public Food updateFoodById(Food food, Integer id) {
		Food existing=getFoodById(id);
		existing.setDescription(food.getDescription());
		existing.setName(food.getName());
		existing.setPrice(food.getPrice());
		return foodRepository.save(existing);
	}

	@Override
	public void deleteById(Integer id) {
	   Food	food=getFoodById(id);
	 List<Restaurant> restaurants=food.getRestaurants();
	 if(restaurants.size()==0) {
		 foodRepository.delete(food);
		 return;
	 }
	 for (Restaurant restaurant:restaurants) {
		 restaurant.getFood().remove(food);
	 }
	 restaurantRepository.saveAll(restaurants);
	 foodRepository.delete(food);
		
	}
  
	


}
