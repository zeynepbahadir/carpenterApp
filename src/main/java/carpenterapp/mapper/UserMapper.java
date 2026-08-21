package carpenterapp.mapper;

import carpenterapp.entity.User;
import carpenterapp.dto.UserDto;

public class UserMapper {
    public static UserDto toUserDto(User user) {
        return new UserDto(user.getId(), user.getUsername());
    }
}
