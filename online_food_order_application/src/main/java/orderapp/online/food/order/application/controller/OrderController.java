package orderapp.online.food.order.application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import orderapp.online.food.order.application.dto.BillResponse;
import orderapp.online.food.order.application.dto.OrderRequest;
import orderapp.online.food.order.application.dto.PaymentDto;
import orderapp.online.food.order.application.dto.ResponseStructure;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.OrderStatus;
import orderapp.online.food.order.application.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/generate-bill")
	public ResponseEntity<ResponseStructure<BillResponse>> generateBill(@RequestBody OrderRequest orderRequest ){
		System.out.println(orderRequest);
		 BillResponse response=orderService.generateBill(orderRequest);
		 ResponseStructure<BillResponse> apiMessage=new ResponseStructure<>();
		 apiMessage.setData(response);
		 apiMessage.setMessage("Bill has been genterated");
		 apiMessage.setStatusCode(HttpStatus.CREATED.value());
		 
		 return ResponseEntity.ok(apiMessage);
	}
	
	@PostMapping("/pay-and-place-order")
	public ResponseEntity<ResponseStructure<PaymentDto>> payAndPlaceOrder(@RequestBody PaymentDto payment){
	   String	response=orderService.payAndPlaceOrder(payment);
	   ResponseStructure<String> apiMesssge=new ResponseStructure<>();
	   apiMesssge.setData(response);
	   apiMesssge.setMessage("order placed");
	   apiMesssge.setStatusCode(HttpStatus.CREATED.value());
	   
	   return new ResponseEntity(apiMesssge,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}/get")
	public ResponseEntity<ResponseStructure<Order>> getOrder(@PathVariable Integer id){
	 Order order=orderService.getOrder(id);
	 ResponseStructure<Order> apiMessage=new ResponseStructure<>();
	 apiMessage.setData(order);
	 apiMessage.setMessage("found");
	 apiMessage.setStatusCode(HttpStatus.OK.value());
	 return ResponseEntity.ok(apiMessage);
	}
   
	@DeleteMapping("/{id}/delete")
	public ResponseEntity deleteOrder(@PathVariable Integer id) {
		orderService.deleteOrder(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
	
	@PatchMapping("{id}/updateStatus")
	public ResponseEntity<ResponseStructure<Order>> updateStatus(@PathVariable Integer id,
			@RequestParam OrderStatus status){
	   Order order=orderService.updateStatusByAdmin(status, id);
	   ResponseStructure<Order> apiMessage=new ResponseStructure<>();
	   apiMessage.setData(order);
	   apiMessage.setMessage("Status updated");
	   apiMessage.setStatusCode(HttpStatus.OK.value());
	   return new ResponseEntity<>(apiMessage,HttpStatus.OK);
	}
	@PatchMapping("/{id}/cancelOrder")
	public ResponseEntity<ResponseStructure<String>> cancelOrder(@PathVariable Integer id){
	   String response=orderService.cancelOrder(id);
	   ResponseStructure<String> apiResponse=new ResponseStructure<>();
	  apiResponse.setData(response);
	  apiResponse.setMessage("Order cancelled");
	  apiResponse.setStatusCode(HttpStatus.OK.value());
	  return ResponseEntity.ok(apiResponse);
	   
	}
	
	
}

