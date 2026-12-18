package jwt.basic.impl.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tokenType;   // always "Bearer"
    private String email;
    private String role;        // "ADMIN" or "USER"
}