package carpenterapp.dto;

public class AddReviewRequest {
    private Long productId;
    private Long userId;
    private String text;
    private Integer rate;

    public AddReviewRequest() {}

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }
}
