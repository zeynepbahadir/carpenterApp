package carpenterapp;

import carpenterapp.dto.OrderDto;
import carpenterapp.entity.Order;
import carpenterapp.entity.User;
import carpenterapp.repository.OrderRepository;
import carpenterapp.repository.UserRepository;
import carpenterapp.service.OrderService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private static final Long USER_ID = 1L;
    private static final String USERNAME = "testUser";
    private static final Double TEST_PRICE = 850.0;
    private static final Long ORDER_ID = 1L;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository, userRepository);
    }

    @Test
    void getOrdersForUser_shouldReturnUsersOrders() {
        // arrange
        User user = createTestUser();
        Order order = createTestOrder(user);

        when(orderRepository.findByUserId(USER_ID)).thenReturn(List.of(order));

        // act
        List<OrderDto> result = orderService.getOrdersForUser(USER_ID);

        // assert
        assertEquals(1, result.size());
        assertEquals(TEST_PRICE, result.get(0).getPrice());
        assertEquals(USERNAME, result.get(0).getUsername());
    }

    @Test
    void getOrdersForUser_shouldReturnEmptyList() {
        // arrange
        when(orderRepository.findByUserId(USER_ID)).thenReturn(List.of());

        // act
        List<OrderDto> result = orderService.getOrdersForUser(USER_ID);

        // assert
        assertTrue(result.isEmpty());
    }

    @Test
    void createOrder_shouldReturnOrderDto_whenUserExists() {
        // arrange
        User user = createTestUser();
        Order savedOrder = createTestOrder(user);

        when(userRepository.findById(USER_ID)).thenReturn(Optional.of(user));
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        // act
        OrderDto result = orderService.createOrder(USER_ID, TEST_PRICE);

        // assert
        assertEquals(ORDER_ID, result.getId());
        assertEquals(TEST_PRICE, result.getPrice());
        assertEquals(USERNAME, result.getUsername());
    }

    @Test
    void createOrder_shouldThrowException_whenUserDoesNotExist() {
        // arrange
        when(userRepository.findById(USER_ID)).thenReturn(Optional.empty());

        // act
        RuntimeException exception = assertThrows(RuntimeException.class,
                                                  () -> orderService.createOrder(USER_ID, TEST_PRICE));

        assertEquals("User not found: " + USER_ID, exception.getMessage());
    }

    private User createTestUser() {
        User user = new User();
        user.setId(USER_ID);
        user.setUsername(USERNAME);
        return user;
    }

    private Order createTestOrder(User user) {
        Order order = new Order();
        order.setId(ORDER_ID);
        order.setPrice(TEST_PRICE);
        order.setUser(user);
        return order;
    }
}
