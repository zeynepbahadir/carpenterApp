package carpenterapp.service;

import carpenterapp.dto.ReviewDto;
import carpenterapp.entity.Review;
import carpenterapp.entity.Product;
import carpenterapp.entity.User;
import carpenterapp.mapper.ReviewMapper;
import carpenterapp.repository.ProductRepository;
import carpenterapp.repository.ReviewRepository;
import carpenterapp.repository.UserRepository;
import java.util.stream.*;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         ProductRepository productRepository,
                         UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<ReviewDto> getReviewsForProduct(Long productId) {
        return reviewRepository.findByProductId(productId).stream()
                               .map(ReviewMapper::toReviewDto)
                               .collect(Collectors.toList());
    }

    @Transactional
    public ReviewDto addReview(Long productId, Long userId, String text, Integer rate) {
        if (rate < 1 || rate > 5) {
            throw new IllegalArgumentException("rate should be between 1 and 5");
        }

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("product not found: " +  productId));

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("user not found: " +  userId));

        Review review = new Review();
        review.setText(text);
        review.setRate(rate);
        review.setProduct(product);
        review.setUser(user);

        Review savedReview = reviewRepository.save(review);
        return ReviewMapper.toReviewDto(savedReview);
    }
}
