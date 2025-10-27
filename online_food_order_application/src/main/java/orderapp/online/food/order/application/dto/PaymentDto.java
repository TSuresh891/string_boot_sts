package orderapp.online.food.order.application.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentDto {
	@NotNull
	@Schema(description ="This field specifies the list of OrderItemRequest objects")
	private List<OrderItemRequest> orderItems;
	
	@Schema(description ="this field specifies if the payment is successful or not",example="true")
	private boolean PaymentSuccessful;
	
	@NotNull
	@Schema(description ="this field specifies the restaurant Id",example="52")
	private Integer restaurantId;
	
	@NotNull
	@Schema(description="this field sepcifies the user ID",example="2")
	private Integer userId;

}
