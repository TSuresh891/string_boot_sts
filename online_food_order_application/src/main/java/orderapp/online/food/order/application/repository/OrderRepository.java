package orderapp.online.food.order.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.online.food.order.application.entity.Order;



public interface OrderRepository extends JpaRepository<Order, Integer> {

}
