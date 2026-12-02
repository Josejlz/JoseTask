package com.josejlz.joseflow.service;

import com.josejlz.joseflow.dto.CreateUserRequest;
import com.josejlz.joseflow.dto.UserResponse;
import com.josejlz.joseflow.model.User;
import com.josejlz.joseflow.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse create(CreateUserRequest request){
        if(userRepository.existsByEmail(request.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ya existe");
        }
        User saved = userRepository.save(new User(request.name(), request.email()));
        return UserResponse.from(saved);
    }

    public UserResponse getById(Long id){
        return userRepository.findById(id)
                .map(UserResponse::from)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public List<UserResponse> getAll() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

}
