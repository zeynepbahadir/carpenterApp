package carpenterapp;

import carpenterapp.dto.UserDto;
import carpenterapp.entity.User;
import carpenterapp.repository.UserRepository;
import carpenterapp.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    private static final Long USER_ID = 1L;
    private static final String USERNAME = "testUser";
    private static final String PASSWORD = "testPassword";

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, passwordEncoder);
    }

    @Test
    void getUserByUsername_shouldReturnUser() {
        // arrange
        User user = createTestUser();

        when(userRepository.findByUsername(USERNAME)).thenReturn(Optional.of(user));

        // act
        UserDto result = userService.getUserByUsername(USERNAME);

        // assert
        assertEquals(USER_ID, result.getId());
        assertEquals(USERNAME, result.getUsername());
    }

    @Test
    void getUserByUsername_shouldThrowException_whenUserDoesNotExist() {
        // arrange
        when(userRepository.findByUsername(USERNAME)).thenReturn(Optional.empty());

        // act
        RuntimeException exception =
            assertThrows(RuntimeException.class,
                         () -> userService.getUserByUsername(USERNAME));

        // assert
        assertEquals("User not found: " + USERNAME, exception.getMessage());
    }

    @Test
    void createUser_shouldCreateUser() {
        // arrange
        User savedUser = createTestUser();
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(passwordEncoder.encode(PASSWORD)).thenReturn(PASSWORD);

        // act
        UserDto result = userService.createUser(USERNAME, PASSWORD);

        // assert
        assertEquals(USER_ID, result.getId());
        assertEquals(USERNAME, result.getUsername());
        verify(passwordEncoder).encode(PASSWORD);
    }

    @Test
    void createUser_shouldThrowException_whenUserAlreadyExists() {
        // arrange
        User existingUser = createTestUser();

        when(userRepository.findByUsername(USERNAME)).thenReturn(Optional.of(existingUser));

        // act
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class,
                         () -> userService.createUser(USERNAME, PASSWORD));

        // assert
        assertEquals("User already exists: " + USERNAME, exception.getMessage());
    }

    private User createTestUser() {
        User user = new User();
        user.setId(USER_ID);
        user.setUsername(USERNAME);
        user.setPassword(PASSWORD);
        return user;
    }
}
