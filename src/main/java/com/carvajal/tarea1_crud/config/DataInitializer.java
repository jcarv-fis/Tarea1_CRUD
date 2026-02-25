package com.carvajal.tarea1_crud.config;

import com.carvajal.tarea1_crud.models.Role;
import com.carvajal.tarea1_crud.models.Usuario;
import com.carvajal.tarea1_crud.repository.RoleRepository;
import com.carvajal.tarea1_crud.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UsuarioRepository usuarioRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (roleRepository.count() == 0) {

            Role superAdminRole = new Role();
            superAdminRole.setName("SUPER-ADMIN-ROLE");

            Role userRole = new Role();
            userRole.setName("USER");

            roleRepository.save(superAdminRole);
            roleRepository.save(userRole);

            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRoles(Set.of(superAdminRole));

            Usuario user = new Usuario();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRoles(Set.of(userRole));

            usuarioRepository.save(admin);
            usuarioRepository.save(user);
        }
    }
}