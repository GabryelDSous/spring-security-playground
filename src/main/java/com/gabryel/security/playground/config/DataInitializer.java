package com.gabryel.security.playground.config;

import com.gabryel.security.playground.model.RoleModel;
import com.gabryel.security.playground.model.UserModel;
import com.gabryel.security.playground.repository.RoleRepository;
import com.gabryel.security.playground.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder encoder
    ){
        return args -> {
            RoleModel userRole = roleRepository.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(new RoleModel("ROLE_USER")));
            RoleModel adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new RoleModel("ROLE_ADMIN")));

            if(userRepository.findByUsername("gabryel").isEmpty()){
                UserModel user = new UserModel();
                user.setUsername("gabryel");
                user.setPassword(encoder.encode("123456"));
                user.getRoles().add(userRole);

                userRepository.save(user);
            }
            if(userRepository.findByUsername("gabryelAdmin").isEmpty()){
                UserModel user = new UserModel();
                user.setUsername("gabryelAdmin");
                user.setPassword(encoder.encode("admin12345"));
                user.getRoles().add(userRole);
                user.getRoles().add(adminRole);

                userRepository.save(user);
            }
        };
    }
}