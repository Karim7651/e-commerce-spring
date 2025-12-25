package dev.karimshaaban.e_commerce.service;

import dev.karimshaaban.e_commerce.dto.UserRequestDTO;
import dev.karimshaaban.e_commerce.dto.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    // Create a new user
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    // Get a single user by id
    UserResponseDTO getUserById(Long id);

    // Get all users with pagination & sorting
    Page<UserResponseDTO> getAllUsers(Pageable pageable);

    // Update an existing user
    UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO);

    // Delete a user
    void deleteUser(Long id);
}