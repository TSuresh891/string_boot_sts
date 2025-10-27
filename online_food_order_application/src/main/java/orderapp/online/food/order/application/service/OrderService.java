package orderapp.online.food.order.application.service;

import orderapp.online.food.order.application.dto.BillResponse;
import orderapp.online.food.order.application.dto.OrderRequest;
import orderapp.online.food.order.application.dto.PaymentDto;
import orderapp.online.food.order.application.entity.Order;
import orderapp.online.food.order.application.entity.OrderStatus;

public interface OrderService {
    
	BillResponse generateBill(OrderRequest orderRequest);

	String payAndPlaceOrder(PaymentDto payment);
	
	void deleteOrder(Integer id);
	
	Order getOrder(Integer id);
	
	Order updateStatusByAdmin(OrderStatus status,Integer id);
	
	String cancelOrder(Integer id);
	
}
