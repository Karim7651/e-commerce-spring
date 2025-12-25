package dev.karimshaaban.e_commerce.service;

import dev.karimshaaban.e_commerce.dto.UserRequestDTO;
import dev.karimshaaban.e_commerce.dto.UserResponseDTO;
import dev.karimshaaban.e_commerce.entity.Role;
import dev.karimshaaban.e_commerce.entity.User;
import dev.karimshaaban.e_commerce.mapper.UserMapper;
import dev.karimshaaban.e_commerce.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RoleService roleService;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper,
                           RoleService roleService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.roleService = roleService;
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        Set<Role> roles = roleService.getRolesByNames(userRequestDTO.getRoles());
        User user = userMapper.toEntity(userRequestDTO, roles);
        User saved = userRepository.save(user);
        return userMapper.toResponseDTO(saved);
    }


    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id " + id));
        return userMapper.toResponseDTO(user);
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(userMapper::toResponseDTO);
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id " + id));

        existingUser.setUsername(userRequestDTO.getUsername());
        existingUser.setEmail(userRequestDTO.getEmail());
        existingUser.setPassword(userRequestDTO.getPassword());
        existingUser.setRoles(roleService.getRolesByNames(userRequestDTO.getRoles()));

        User updated = userRepository.save(existingUser);
        return userMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }
}
