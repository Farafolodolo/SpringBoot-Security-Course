package com.biblioteca.biblioteca_app.controllers;

import com.biblioteca.biblioteca_app.Services.RegisterService;
import com.biblioteca.biblioteca_app.model.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthorizationController {
    @Autowired
    private RegisterService registerServ;

    @Autowired
    private AuthenticationManager authManager;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
        try{
            User user_inserted = registerServ.registerUser(user.getUsername(), user.getPassword());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("redirectUrl", "/view/auth/login");
            response.put("message", "Lol");
            return ResponseEntity.ok(response);
        } catch (AuthenticationException e){
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("redirectUrl", "/view/auth/register");
            response.put("message", "Something went wrong in the API");
            return  ResponseEntity.ok(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User request, HttpServletRequest httpRequest) {
        try {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());

            Authentication auth = authManager.authenticate(authToken);

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(auth);
            SecurityContextHolder.setContext(context);

            HttpSessionSecurityContextRepository repo = new HttpSessionSecurityContextRepository();
            repo.saveContext(context, httpRequest, null);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("redirectUrl", "/view/control/biblioteca");
            response.put("message", "");
            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Credenciales incorrectas");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

}
