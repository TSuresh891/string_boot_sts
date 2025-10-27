package orderapp.online.food.order.application.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import orderapp.online.food.order.application.dto.ResponseStructure;
import orderapp.online.food.order.application.entity.Food;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.Restaurant;
import orderapp.online.food.order.application.service.RestaurantService;
@RequestMapping("/restaurant/api")
@RestController
public class RestaurantController {
	@Autowired
	RestaurantService restaurantService;
	
	@PostMapping("/save")
  public ResponseEntity<ResponseStructure<Restaurant>> createRestaurant(@RequestBody Restaurant restaurant){
	 Restaurant response=restaurantService.createRestaurant(restaurant);
	  ResponseStructure apiResponse= new ResponseStructure();
	  apiResponse.setData(response);
	  apiResponse.setStatusCode(HttpStatus.CREATED.value());
	  apiResponse.setMessage("Restaurant object created successfully");
	  return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
  }
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable Integer id){
	  Restaurant response=restaurantService.getById(id);
	 ResponseStructure apiMessage = new  ResponseStructure<>(); 
	  apiMessage.setData(response);
	  apiMessage.setMessage("Restaurant is found");
	  apiMessage.setStatusCode(HttpStatus.OK.value());
	  
	  return new ResponseEntity<>(apiMessage,HttpStatus.CREATED);
	}
//	@GetMapping("/getAll")
//	public ResponseEntity<ResponseStructure<List<Restaurant>>> findAllRestaurant(){
//		List<Restaurant> response=restaurantService.findAllRestaurants();
//		ResponseStructure<List<Restaurant>> apiMessage = new ResponseStructure();
//		apiMessage.setData(response);
//		apiMessage.setMessage("List of all Restaurants");
//		apiMessage.setStatusCode(HttpStatus.OK.value());
//		
//		return ResponseEntity.ok(apiMessage);// another way to create the object of ResponseEntity.
//	}
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<Page>> getAllRestaurants(
			@RequestParam(defaultValue="0",required=false)int pageNum,
			@RequestParam(defaultValue="5",required=false)int pageSize,
			@RequestParam(defaultValue="createdAt",required=false)String sortBy){
		Page response=restaurantService.getAllRestaurants(pageNum, pageSize,sortBy);
		ResponseStructure<Page> apiResponse=new ResponseStructure();
		apiResponse.setData(response);
		apiResponse.setMessage("Api ran successfully");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@PutMapping("/updateRestaurant/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> updateReEntity(@PathVariable Integer id,@RequestBody Restaurant restaurant){
		Restaurant updated=restaurantService.updateRestaurant(id, restaurant);
		ResponseStructure<Restaurant> apiResponse =new ResponseStructure<>();
		apiResponse.setData(updated);
		apiResponse.setMessage("Restaurant Object Updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	@DeleteMapping("/deleteRestaurant/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> deleteRestaurant(@PathVariable Integer id){
		restaurantService.deleteRestaurant(id);
		// here we are not creating ResponseStructure because we deleteing 
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStructure<Restaurant>> assignFood(@PathVariable Integer restaurantId, @RequestBody Set<Integer> food){
		Restaurant restaurant = restaurantService.assignFood(restaurantId, food);
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMessage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	@GetMapping("/{id}/getAll")
	public ResponseEntity<ResponseStructure<List<Food>>> getFoodByRestaurantId(@PathVariable Integer id){
		
		ResponseStructure<List<Food>> apiMessage=new ResponseStructure<>();
		apiMessage.setData(restaurantService.findFoodByRestaurantId(id));
		apiMessage.setMessage("Food items Found");
		apiMessage.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiMessage);
	}
	
	@GetMapping("/{Id}/getAllOrders")
	public ResponseEntity<ResponseStructure<List<Order>>> getOrdersByRestaurant(@PathVariable Integer id){
		ResponseStructure<List<Order>> apiMessage=new ResponseStructure<>();
		apiMessage.setData(restaurantService.findOrderByRestaurantId(id));
		apiMessage.setMessage("Orders food");
		apiMessage.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiMessage);
		
	}
}