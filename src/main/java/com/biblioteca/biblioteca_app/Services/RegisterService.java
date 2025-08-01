package com.biblioteca.biblioteca_app.Services;

import com.biblioteca.biblioteca_app.exceptions.UsernameAlreadyExistsException;
import com.biblioteca.biblioteca_app.model.Role;
import com.biblioteca.biblioteca_app.model.User;
import com.biblioteca.biblioteca_app.repositories.RoleRepository;
import com.biblioteca.biblioteca_app.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.apache.tomcat.util.buf.UEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private RoleRepository roleRepo;
    @Autowired
    private PasswordEncoder encoder;

    @Transactional
    public User registerUser(String username, String password){
        if(userRepo.findByUsername(username).isPresent()){
            throw new UsernameAlreadyExistsException("the username is already on the database");
        }
        User user_inserted = new User();
        user_inserted.setUsername(username);
        user_inserted.setPassword(encoder.encode(password));
        Role role = roleRepo.findByName("ROLE_USER").orElseThrow(() -> new RuntimeException("Role was not found"));
        user_inserted.setRoles(List.of(role));
        return userRepo.save(user_inserted);
    }
}