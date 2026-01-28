package net.javaguides.springboot.restfulwebservices.service;

import net.javaguides.springboot.restfulwebservices.dto.UserDto;
import net.javaguides.springboot.restfulwebservices.entity.User;
import net.javaguides.springboot.restfulwebservices.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserDto createUser(UserDto user);
    Optional<UserDto> getUserById(Long id) ;
    List<UserDto> getAllUsers();
    UserDto updateUser(UserDto user);
    UserDto deleteUser(Long id);
}
