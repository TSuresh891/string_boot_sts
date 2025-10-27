package orderapp.online.food.order.application.controller;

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
import orderapp.online.food.order.application.service.FoodService;

@RestController
@RequestMapping("/food/api")
public class FoodController {
	@Autowired
	private FoodService foodService;
	@PostMapping("/create")
	public ResponseEntity<ResponseStructure<Food>> createFood(@RequestBody Food food){
		Food response=foodService.createFood(food);
		ResponseStructure<Food> apiResponse=new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Food added successfully");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Food>> getFoodById(@PathVariable Integer id){
		Food food=foodService.getFoodById(id);
		ResponseStructure<Food> apiResponse=new ResponseStructure<>();
		apiResponse.setData(food);
		apiResponse.setMessage("Food was found");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);

	}
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<Page<Food>>> getAllFoods(
			@RequestParam(defaultValue = "0",required = false) Integer pageNum,
			@RequestParam(defaultValue = "2",required = false) Integer pageSize){
		    Page<Food>	pageable=foodService.getAllFood(pageNum,pageSize);

		    ResponseStructure<Page<Food>> apiMessage=new ResponseStructure<>();
		    apiMessage.setData(pageable);
		    apiMessage.setMessage("Data found");
		    apiMessage.setStatusCode(HttpStatus.OK.value());
		    
		    return ResponseEntity.ok(apiMessage);
	}
	
	@PutMapping("/updateFood/{id}")
	public ResponseEntity<ResponseStructure<Food>> updateByid(@RequestBody Food food,@PathVariable Integer id){
	   Food	foodItem=foodService.updateFoodById(food,id);
	   ResponseStructure<Food> apiMessage=new ResponseStructure<>();
	   apiMessage.setData(foodItem);
	   apiMessage.setMessage("Data is updated");
	   apiMessage.setStatusCode(HttpStatus.OK.value());
	   
	   return ResponseEntity.ok(apiMessage);
	}
	
	@DeleteMapping("deleteFood/{id}")
	public ResponseEntity deleteById(@PathVariable Integer id) {
		foodService.deleteById(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
}
