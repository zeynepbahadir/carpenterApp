package carpenterapp.mapper;

import carpenterapp.dto.ReviewDto;
import carpenterapp.entity.Review;

public class ReviewMapper {
    public static ReviewDto toReviewDto(Review review) {
        return new ReviewDto(
            review.getId(),
            review.getText(),
            review.getRate(),
            review.getUser().getUsername()
        );
    }
}
