package carpenterapp.service;

import carpenterapp.dto.OrderDto;
import carpenterapp.entity.Order;
import carpenterapp.entity.User;
import carpenterapp.mapper.OrderMapper;
import carpenterapp.repository.OrderRepository;
import carpenterapp.repository.UserRepository;
import java.util.stream.*;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getOrdersForUser(Long userId) {
        return orderRepository.findByUserId(userId).stream().map(OrderMapper::toOrderDto).collect(Collectors.toList());
    }

    @Transactional
    public OrderDto createOrder(Long userId, Double price) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        Order order = new Order();
        order.setPrice(price);
        order.setUser(user);

        Order savedOrder = orderRepository.save(order);
        return OrderMapper.toOrderDto(savedOrder);
    }
}
