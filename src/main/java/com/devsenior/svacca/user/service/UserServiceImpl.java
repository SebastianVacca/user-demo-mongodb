package com.devsenior.svacca.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsenior.svacca.user.exception.UserAlreadyExistException;
import com.devsenior.svacca.user.exception.UserNotFoundException;
import com.devsenior.svacca.user.mapper.UserMapper;
import com.devsenior.svacca.user.model.dto.UserRequest;
import com.devsenior.svacca.user.model.dto.UserResponse;
import com.devsenior.svacca.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(
            UserRepository userRepository,
            UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponse save(UserRequest user) {
        if(userRepository.existsByUserName(user.getUserName())){
            throw new UserAlreadyExistException();
        }

        // registrado)

        // Convertir el requeste a document
        var document = userMapper.toDocument(user);

        // Almacenar un documento
        document = userRepository.save(document);

        // convertir el documento guardado en response
        var response = userMapper.toResponse(document);

        // retornar el response
        return response;
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
            .map(userMapper::toResponse)
            .collect(Collectors.toList());
    }

    @Override
    public UserResponse getById(String id) {
        return userRepository.findById(id)
            .map(userMapper::toResponse)
            .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public void delete(String id) {
        userRepository.deleteById(id);;
    }

    @Override
    public UserResponse getByUserName(String userName) {
        return userRepository.findByUserName(userName)
            .map(userMapper::toResponse)
            .orElseThrow(() -> new UserNotFoundException("No existe un usuario con el nombre de usario dado"));
    }

}
