package com.ecommerce.service;

import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.RegisterRequest;
import com.ecommerce.entity.User;
import com.ecommerce.exception.InvalidCredentialsException;
import com.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {
    private final UserRepository users = mock(UserRepository.class);
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final AuthService service = new AuthService(users, encoder);

    private RegisterRequest registration(String password) {
        RegisterRequest request = new RegisterRequest();
        request.setName("Demo Customer");
        request.setEmail("demo@example.com");
        request.setPassword(password);
        return request;
    }

    @Test void registrationStoresHash() {
        when(users.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        User user = service.register(registration("test-password-123"));
        assertNotEquals("test-password-123", user.getPassword());
        assertTrue(encoder.matches("test-password-123", user.getPassword()));
    }

    @Test void duplicateEmailRejected() {
        when(users.existsByEmail("demo@example.com")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.register(registration("test-password-123")));
        verify(users, never()).save(any(User.class));
    }

    @Test void rejectsOversizedBcryptInput() {
        assertThrows(IllegalArgumentException.class, () -> service.register(registration("a".repeat(73))));
        verify(users, never()).save(any(User.class));
    }

    @Test void incorrectPasswordRejected() {
        User user = new User();
        user.setPassword(encoder.encode("test-password-123"));
        when(users.findByEmail("demo@example.com")).thenReturn(Optional.of(user));
        LoginRequest request = new LoginRequest();
        request.setEmail("demo@example.com");
        request.setPassword("wrong-password");
        assertThrows(InvalidCredentialsException.class, () -> service.login(request));
    }
}
