package carpenterapp.mapper;

import carpenterapp.dto.ProductDetailDto;
import carpenterapp.dto.ProductSummaryDto;
import carpenterapp.dto.ReviewDto;
import carpenterapp.entity.Product;
import carpenterapp.entity.Review;
import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {

    public static ProductSummaryDto toSummaryDto(Product product) {
        return new ProductSummaryDto(
            product.getId(),
            product.getName(),
            product.getImage()
        );
    }

    public static ProductDetailDto toDetailDto(Product product) {
        ProductDetailDto dto = new ProductDetailDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setImage(product.getImage());
        dto.setSizes(product.getSizes());
        dto.setPrice(product.getPrice());

        List<ReviewDto> reviewDtos = product.getReviews().stream()
            .map(ReviewMapper::toReviewDto)
            .collect(Collectors.toList());
        dto.setReviews(reviewDtos);

        return dto;
    }
}
