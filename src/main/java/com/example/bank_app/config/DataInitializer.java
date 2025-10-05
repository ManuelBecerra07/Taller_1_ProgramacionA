package com.example.bank_app.config;

import com.example.bank_app.model.Role;
import com.example.bank_app.model.Usuario;
import com.example.bank_app.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {

    private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        if (userRepository.count() == 0) {
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("1234"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            Usuario empleado = new Usuario();
            empleado.setUsername("user");
            empleado.setPassword(passwordEncoder.encode("1234"));
            empleado.setRole(Role.EMPLEADO);
            userRepository.save(empleado);

            Usuario cliente = new Usuario();
            cliente.setUsername("user");
            cliente.setPassword(passwordEncoder.encode("1234"));
            cliente.setRole(Role.CLIENTE);
            userRepository.save(cliente);
        }
    }
}










