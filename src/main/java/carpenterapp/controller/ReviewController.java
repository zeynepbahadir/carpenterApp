package carpenterapp.controller;

import carpenterapp.dto.ReviewDto;
import carpenterapp.service.ReviewService;
import carpenterapp.dto.AddReviewRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public List<ReviewDto> getReviewsForProduct(@RequestParam Long productId) {
        return reviewService.getReviewsForProduct(productId);
    }

    @PostMapping
    public ReviewDto addReview(@RequestBody AddReviewRequest reviewRequest) {
        return reviewService.addReview(reviewRequest.getProductId(),
                                       reviewRequest.getUserId(),
                                       reviewRequest.getText(),
                                       reviewRequest.getRate());
    }
}
