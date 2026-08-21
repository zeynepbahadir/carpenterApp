package carpenterapp.controller;

import carpenterapp.dto.UserDto;
import carpenterapp.entity.User;
import carpenterapp.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    public UserDto getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

    @PostMapping
    public UserDto createUser(@RequestBody User user) {
        return userService.createUser(user.getUsername(), user.getPassword());
    }
}
