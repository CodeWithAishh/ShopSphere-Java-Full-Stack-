package com.ecommerce.controller;
import com.ecommerce.dto.RegisterRequest; import com.ecommerce.dto.LoginRequest; import com.ecommerce.entity.User; import com.ecommerce.service.AuthService;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService authService; public AuthController(AuthService authService){this.authService=authService;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request){ User u=authService.register(request); return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Registration successful","id",u.getId(),"name",u.getName(),"email",u.getEmail())); }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){ User u=authService.login(request); return ResponseEntity.ok(Map.of("message","Login successful","id",u.getId(),"name",u.getName(),"email",u.getEmail())); }
}
