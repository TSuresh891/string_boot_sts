package orderapp.online.food.order.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.online.food.order.application.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem,Integer>{

}
