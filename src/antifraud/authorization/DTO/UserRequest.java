package antifraud.authorization.DTO;

import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String name,
        @NotBlank String username,
        @NotBlank String password
) {
}
