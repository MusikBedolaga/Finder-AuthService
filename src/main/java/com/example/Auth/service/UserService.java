package com.example.Auth.service;

import com.example.Auth.entity.Role;
import com.example.Auth.entity.User;
import com.example.Auth.exception.RoleNotFoundException;
import com.example.Auth.exception.UserAlreadyExistsException;
import com.example.Auth.repository.RoleRepository;
import com.example.Auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;


    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(
                        String.format("Пользователь '%s' не найден", username)
        ));

        SimpleGrantedAuthority authority =
                new SimpleGrantedAuthority("ROLE_" + user.getRole().getRole().name());

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(authority)
        );
    }

    public void createNewUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("Пользователь с таким именем уже существует");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("Пользователь с таким email уже существует");
        }

        Role userRole = roleRepository.findByRole(Role.RoleName.USER)
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));
        user.setRole(userRole);

        userRepository.save(user);
    }

    public void changeUserRole(String username, Role.RoleName newRoleName) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь с таким именем не найден"));

        Role role = roleRepository.findByRole(newRoleName)
                .orElseThrow(() -> new RoleNotFoundException("Роль USER не найдена"));

        user.setRole(role);

        userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User registerOAuthUser(String email, String name) {
        Role userRole = roleRepository.findByRole(Role.RoleName.USER)
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));

        User user = new User();
        user.setUsername(name);
        user.setEmail(email);
        user.setPassword("");
        user.setRole(userRole);

        return userRepository.save(user);
    }

}
