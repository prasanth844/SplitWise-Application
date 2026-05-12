package com.accciojob.splitwise.service;

import com.accciojob.splitwise.dto.UserRequestDto;
import com.accciojob.splitwise.dto.UserResponseDto;
import com.accciojob.splitwise.model.User;
import com.accciojob.splitwise.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public UserResponseDto createUser(UserRequestDto userRequestDto){
        User user = new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());

        User savedUser = userRepository.save(user);

        UserResponseDto response = new UserResponseDto();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        return response;
    }

    public UserResponseDto getUserById(int id){
        User user = userRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("user not fount"+id));

        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setEmail(user.getEmail());
        return responseDto;
    }

    public void deleteUser(int id){
        userRepository.deleteById(id);
    }
}
