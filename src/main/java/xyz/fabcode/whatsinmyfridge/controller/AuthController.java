package xyz.fabcode.whatsinmyfridge.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.web.bind.annotation.*;
import xyz.fabcode.whatsinmyfridge.data.dtos.ModifyPasswordRequest;
import xyz.fabcode.whatsinmyfridge.data.dtos.UserDTO;
import xyz.fabcode.whatsinmyfridge.services.UserService;
import xyz.fabcode.whatsinmyfridge.services.auth.AuthService;
import xyz.fabcode.whatsinmyfridge.services.auth.JWTService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserService userService;
    private final JWTService jWTService;
    private final JwtDecoder jwtDecoder;

    public record LoginRequest(String username, String password) {
    }

    public record TokenResponse(String token) {
    }

    private final AuthService authService;

    public AuthController(AuthService authService, UserService userService, JWTService jWTService, JwtDecoder jwtDecoder) {
        this.authService = authService;
        this.userService = userService;
        this.jWTService = jWTService;
        this.jwtDecoder = jwtDecoder;
    }

    @PostMapping
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        try {
            String token = authService.authenticate(request.username(), request.password());
            return ResponseEntity.ok(new TokenResponse(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/current")
    public ResponseEntity<UserDetails> getCurrentUser(@RequestHeader String authorization) {
        String subject = jwtDecoder.decode(authorization.replaceAll("Bearer ", "")).getSubject();
        UserDetails dto = userService.loadUserByUsername(subject);
        return ResponseEntity.status(200).body(dto);
    }

    @PostMapping("/modify-password")
    public ResponseEntity<Void> modifyUserPassword(@RequestBody ModifyPasswordRequest modifyPasswordRequest) {
        boolean success = userService.modifyPassword(modifyPasswordRequest);
        return ResponseEntity.status(success ? 200: 400).build();
    }
}
