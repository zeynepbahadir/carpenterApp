package carpenterapp.dto;

public class CreateOrderRequest {
    private Long userId;
    private Double price;

    public CreateOrderRequest() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
