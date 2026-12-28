package com.lifelink.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lifelink.entity.Role;
import com.lifelink.enums.RoleName;
import com.lifelink.repository.RoleRepository;

@Configuration
public class RoleDataInitializer {

	@Bean
	ApplicationRunner initializeRoles(RoleRepository roleRepository) {

		return args -> {
			createRole(roleRepository, RoleName.ADMIN, "Platform administrator");
			createRole(roleRepository, RoleName.USER, "Regular registered user");
			createRole(roleRepository, RoleName.HOSPITAL, "Hospital or blood bank account");
		};
	}

	private void createRole(RoleRepository roleRepository, RoleName roleName, String description) {

		if (!roleRepository.existsByName(roleName)) {

			Role role = new Role(roleName, description);

			roleRepository.save(role);

			System.out.println("Created default role: " + roleName);
		}
	}
}
