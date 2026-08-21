package carpenterapp.dto;

public class OrderDto {
    private Long id;
    private Double price;
    private String username;

    public OrderDto() {}

    public OrderDto(Long id, Double price, String username) {
        this.id = id;
        this.price = price;
        this.username = username;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
