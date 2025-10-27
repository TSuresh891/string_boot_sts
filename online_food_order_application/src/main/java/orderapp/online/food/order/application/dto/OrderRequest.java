package orderapp.online.food.order.application.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
	@NotNull
   private List<OrderItemRequest> orderItems;
	@NotNull(message="resaturant ID cannot be null")
   private Integer restaurantId;
   
}
