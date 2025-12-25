package dev.karimshaaban.e_commerce.mapper;

import dev.karimshaaban.e_commerce.dto.UserRequestDTO;
import dev.karimshaaban.e_commerce.dto.UserResponseDTO;
import dev.karimshaaban.e_commerce.entity.Role;
import dev.karimshaaban.e_commerce.entity.User;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponseDTO toResponseDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roles(user.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet()))
                .build();
    }

    public User toEntity(UserRequestDTO dto, Set<Role> roles) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRoles(roles); // Service converts strings -> Role entities
        return user;
    }
}
