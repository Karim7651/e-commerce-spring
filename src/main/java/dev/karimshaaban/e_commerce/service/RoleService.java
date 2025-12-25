package dev.karimshaaban.e_commerce.service;

import dev.karimshaaban.e_commerce.entity.Role;

import java.util.Set;

public interface RoleService {

    Set<Role> getRolesByNames(Set<String> roleNames);

    Set<Role> getAllRoles(); // must return exactly Set<Role>
}
