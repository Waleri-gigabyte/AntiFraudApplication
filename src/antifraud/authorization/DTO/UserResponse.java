package antifraud.authorization.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserResponse(
        @NotNull Long id,
        @NotBlank String name,
        @NotBlank String username
) {
}
