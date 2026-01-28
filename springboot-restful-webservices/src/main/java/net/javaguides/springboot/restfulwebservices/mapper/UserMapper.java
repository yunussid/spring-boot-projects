package net.javaguides.springboot.restfulwebservices.mapper;

import net.javaguides.springboot.restfulwebservices.dto.UserDto;
import net.javaguides.springboot.restfulwebservices.entity.User;

public class UserMapper {

    public static UserDto mapToDto(User user){
        return new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
    }

    public static User mapToEntity(UserDto userDto){
        return new User(
                userDto.getId(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail()
        );
    }
}
