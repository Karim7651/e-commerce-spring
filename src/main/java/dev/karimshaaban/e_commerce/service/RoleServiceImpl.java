package dev.karimshaaban.e_commerce.service;

import dev.karimshaaban.e_commerce.entity.Role;
import dev.karimshaaban.e_commerce.repository.RoleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Autowired
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Set<Role> getRolesByNames(Set<String> roleNames) {
        Set<Role> roles = roleRepository.findByNameIn(roleNames);
        if (roles.size() != roleNames.size()) {
            throw new EntityNotFoundException("One or more roles not found: " + roleNames);
        }
        return roles;
    }

    @Override
    public Set<Role> getAllRoles() {
        return Set.copyOf(roleRepository.findAll());
    }
}
