package orderapp.online.food.order.application.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import orderapp.online.food.order.application.dto.BillResponse;
import orderapp.online.food.order.application.dto.OrderItemRequest;
import orderapp.online.food.order.application.dto.OrderRequest;
import orderapp.online.food.order.application.dto.PaymentDto;
import orderapp.online.food.order.application.entity.Food;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.OrderItem;
import orderapp.online.food.order.application.entity.OrderStatus;
import orderapp.online.food.order.application.entity.Restaurant;
import orderapp.online.food.order.application.entity.User;
import orderapp.online.food.order.application.exception.PaymentFailedException;
import orderapp.online.food.order.application.repository.OrderRepository;
import orderapp.online.food.order.application.service.FoodService;
import orderapp.online.food.order.application.service.OrderService;
import orderapp.online.food.order.application.service.RestaurantService;
import orderapp.online.food.order.application.service.UserService;

@Service
@RequiredArgsConstructor
public class OrderServiceImplementation implements OrderService{

	private final OrderRepository orderRepository;
	private final RestaurantService restaurantService;
	private final FoodService foodService;
	private final UserService userService;


	@Override
	public BillResponse generateBill(OrderRequest orderRequest) {
		Restaurant restaurant=restaurantService.getById(orderRequest.getRestaurantId());
		StringBuilder summary = new StringBuilder();

		float totalPrice=0;

		for(OrderItemRequest orderItem:orderRequest.getOrderItems()) {
			Food	food=foodService.getFoodById(orderItem.getFoodId());
			float price=food.getPrice()*orderItem.getQuantity();
			totalPrice +=price;
			summary.append(food.getName()).append(" x ").append(orderItem.getQuantity()).
			append("-").append(price).append("\n");
		}
		return new BillResponse(restaurant.getName(),summary.toString(),totalPrice);
	}

	@Override
	public String payAndPlaceOrder(PaymentDto payment) {
		//simulate payment
		if(payment.isPaymentSuccessful()) {
			Order order = new Order();
			order.setStatus(OrderStatus.PLACED);

			Restaurant restaurant = restaurantService.getById(payment.getRestaurantId());
			//set restaurant to order
			order.setRestaurant(restaurant);
			
			//set user to order
			User user=userService.getUser(payment.getUserId());
			order.setUser(user);

			List items = new ArrayList<>();
			double totalPrice=0;

			for(OrderItemRequest request:payment.getOrderItems()) {
				Food food = foodService.getFoodById(request.getFoodId());

				OrderItem orderItem = new OrderItem();
				orderItem.setFood(food);
				orderItem.setQuantity(request.getQuantity());
				orderItem.setOrder(order);

				items.add(orderItem);
				double price=food.getPrice() * request.getQuantity();
				totalPrice+=price;
			}
			order.setTotalPrice(totalPrice);
			order.setOrderItems(items);
			orderRepository.save(order);
			return "order has been placed";

		}
		else {
			throw new PaymentFailedException("Payment was not successfull ,hence order cannot br placed");
		}

	}

	@Override
	public void deleteOrder(Integer id) {
		Order	order=getOrder(id);
		orderRepository.delete(order);

	}

	@Override
	public Order getOrder(Integer id) {
		Optional<Order>	order=orderRepository.findById(id);
		if(order.isPresent()) {
			return order.get();
		}
		throw new NoSuchElementException("Order with id "+id+" does not exist");
	}

	@Override
	public Order updateStatusByAdmin(OrderStatus status, Integer id) {
		Order order=getOrder(id);
		order.setStatus(status);
		return orderRepository.save(order);
	}

	@Override
	public String cancelOrder(Integer id) {
		Order order=getOrder(id);
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		return "Order cancelled your money will be refunded in 2 bussiness houres";
	}

}
