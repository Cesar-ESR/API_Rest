package com.Api_rest.API_rest;

import com.Api_rest.API_rest.Model.Role;
import com.Api_rest.API_rest.Model.RoleName;
import com.Api_rest.API_rest.User.User;

import java.util.Set;

public class TestUserRoles {
    public static void main(String[] args) {
        User user = new User();
        user.setEmail("admin@example.com");
        user.setPassword("securepassword");

        Role adminRole = new Role(RoleName.ROLE_ADMIN);
        user.setRoles(Set.of(adminRole));

        boolean tieneRolAdmin = user.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        System.out.println("¿Tiene ROLE_ADMIN? " + tieneRolAdmin); // Debería imprimir true
    }
}
