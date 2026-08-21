package carpenterapp.mapper;

import carpenterapp.dto.OrderDto;
import carpenterapp.entity.Order;

public class OrderMapper {
    public static OrderDto toOrderDto(Order order) {
        return new OrderDto(
            order.getId(),
            order.getPrice(),
            order.getUser().getUsername()
        );
    }
}
