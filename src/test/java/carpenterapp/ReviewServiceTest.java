package carpenterapp;

import carpenterapp.dto.ReviewDto;
import carpenterapp.entity.Product;
import carpenterapp.entity.Review;
import carpenterapp.entity.User;
import carpenterapp.repository.ProductRepository;
import carpenterapp.repository.ReviewRepository;
import carpenterapp.repository.UserRepository;
import carpenterapp.service.ReviewService;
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
class ReviewServiceTest {

    private static final Long PRODUCT_ID = 1L;
    private static final Long USER_ID = 1L;
    private static final String USERNAME = "zeynep";
    private static final String REVIEW_TEXT = "Very good";
    private static final Integer VALID_RATE = 5;

    @Mock
    private ReviewRepository reviewRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private UserRepository userRepository;

    private ReviewService reviewService;

    @BeforeEach
    void setUp() {
        reviewService = new ReviewService(reviewRepository,  productRepository, userRepository);
    }

    @Test
    void getReviewsForProduct_shouldReturnReviewsOfProduct() {
        // arrange
        Product product = createTestProduct();
        User user = createTestUser();
        Review review = createTestReview(PRODUCT_ID, product, user);

        when(reviewRepository.findByProductId(PRODUCT_ID)).thenReturn(List.of(review));

        // act
        List<ReviewDto> result = reviewService.getReviewsForProduct(PRODUCT_ID);

        // assert
        assertEquals(1, result.size());
        assertEquals(REVIEW_TEXT, result.get(0).getText());
        assertEquals(USERNAME, result.get(0).getUsername());
    }

    @Test
    void getReviewsForProduct_shouldReturnEmptyList() {
        // arrange
        when(reviewRepository.findByProductId(PRODUCT_ID)).thenReturn(List.of());

        // act
        List<ReviewDto> result = reviewService.getReviewsForProduct(PRODUCT_ID);

        // assert
        assertEquals(0, result.size());
    }

    @Test
    void addReview_shouldReturnReviewDto_whenInputIsValid() {
        // arrange
        Product product = createTestProduct();
        User user = createTestUser();
        Review savedReview = createTestReview(PRODUCT_ID, product, user);

        when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(product));
        when(userRepository.findById(USER_ID)).thenReturn(Optional.of(user));
        when(reviewRepository.save(any(Review.class))).thenReturn(savedReview);

        // act
        ReviewDto result = reviewService.addReview(PRODUCT_ID, USER_ID, REVIEW_TEXT, VALID_RATE);

        // assert
        assertEquals(REVIEW_TEXT, result.getText());
        assertEquals(VALID_RATE, result.getRate());
        assertEquals(USERNAME, result.getUsername());
    }

    @Test
    void addReview_shouldThrowException_whenRateIsTooLow() {
        // act
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class,
                         () -> reviewService.addReview(PRODUCT_ID, USER_ID, REVIEW_TEXT, 0));
        // assert
        assertEquals("rate should be between 1 and 5", exception.getMessage());
    }

    @Test
    void addReview_shouldThrowException_whenRateIsTooHigh() {
        // act
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class,
                         () -> reviewService.addReview(PRODUCT_ID, USER_ID, REVIEW_TEXT, 6));
        // assert
        assertEquals("rate should be between 1 and 5", exception.getMessage());
    }

    @Test
    void addReview_shouldThrowException_whenProductDoesNotExist() {
        // arrange
        when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.empty());

        // act
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class,
                     () -> reviewService.addReview(PRODUCT_ID, USER_ID, REVIEW_TEXT, VALID_RATE));

        // assert
        assertEquals("product not found: " + PRODUCT_ID, exception.getMessage());
    }

    @Test
    void addReview_shouldThrowException_whenUserDoesNotExist() {
        // arrange
        Product product = createTestProduct();
        when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(product));
        when(userRepository.findById(USER_ID)).thenReturn(Optional.empty());

        // act
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class,
                        () -> reviewService.addReview(PRODUCT_ID, USER_ID, REVIEW_TEXT, VALID_RATE));

        // assert
        assertEquals("user not found: " + USER_ID, exception.getMessage());
    }

    private Product createTestProduct() {
        Product product = new Product();
        product.setId(PRODUCT_ID);
        return product;
    }

    private User createTestUser() {
        User user = new User();
        user.setId(PRODUCT_ID);
        user.setUsername(USERNAME);
        return user;
    }

    private Review createTestReview(Long id, Product product, User user) {
        Review review = new Review();
        review.setId(id);
        review.setText(REVIEW_TEXT);
        review.setRate(VALID_RATE);
        review.setProduct(product);
        review.setUser(user);
        return review;
    }
}
