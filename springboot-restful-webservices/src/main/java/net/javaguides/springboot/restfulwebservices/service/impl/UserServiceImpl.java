package net.javaguides.springboot.restfulwebservices.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.springboot.restfulwebservices.dto.UserDto;
import net.javaguides.springboot.restfulwebservices.entity.User;
import net.javaguides.springboot.restfulwebservices.exception.EmailAlreadyExistsException;
import net.javaguides.springboot.restfulwebservices.exception.ResourceNotFoundException;
import net.javaguides.springboot.restfulwebservices.mapper.UserMapper;
import net.javaguides.springboot.restfulwebservices.repository.UserRepository;
import net.javaguides.springboot.restfulwebservices.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private ModelMapper modelMapper;

    private UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto userDto) {
//        User user=UserMapper.mapToEntity(userDto);
        Optional<User> existingUser=userRepository.findByEmail(userDto.getEmail());
        if(existingUser.isPresent()){
            throw new EmailAlreadyExistsException("User with email "+userDto.getEmail()+" already exists");
        }
        User user=modelMapper.map(userDto, User.class);
        User savedUser=userRepository.save(user);
//        return UserMapper.mapToDto(savedUser);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto getUserById(Long id) {

        Optional<User> user= userRepository.findById(id);

        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User>users= userRepository.findAll();
        return users.stream().map(user -> modelMapper.map(user, UserDto.class)).toList();
//        return users.stream().map(UserMapper::mapToDto).toList();
    }

    @Override
    public UserDto updateUser( UserDto user) {
        User existingUser = userRepository.findById(user.getId()).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        User savedUser= userRepository.save(existingUser);
        return UserMapper.mapToDto(savedUser);
    }

    @Override
    public UserDto deleteUser(Long id) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.deleteById(id);
        return modelMapper.map(existingUser, UserDto.class);
    }
}
