package carpenterapp.dto;

import java.util.List;

public class ProductDetailDto {
    private Long id;
    private String name;
    private String image;
    private String sizes;
    private Double price;
    private List<ReviewDto> reviews;

    public ProductDetailDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getSizes() { return sizes; }
    public void setSizes(String sizes) { this.sizes = sizes; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<ReviewDto> getReviews() { return reviews; }
    public void setReviews(List<ReviewDto> reviews) { this.reviews = reviews; }
}
