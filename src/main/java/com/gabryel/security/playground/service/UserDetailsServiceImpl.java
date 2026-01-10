package com.gabryel.security.playground.service;

import com.gabryel.security.playground.model.UserModel;
import com.gabryel.security.playground.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username){
        UserModel userModel = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return User.builder()
                .username(userModel.getUsername())
                .password(userModel.getPassword())
                .authorities(
                        userModel.getRoles().stream()
                                .map(roleModel -> new SimpleGrantedAuthority(roleModel.getName()))
                                .toList()
                )
                .accountExpired(!userModel.isAccountNonExpired())
                .accountLocked(!userModel.isAccountNonLocked())
                .credentialsExpired(!userModel.isCredentialsNonExpired())
                .disabled(!userModel.isEnabled())
                .build();
    }
}
