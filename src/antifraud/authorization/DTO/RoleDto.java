package antifraud.authorization.DTO;

import antifraud.config.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class RoleDto {

    public record Request (
            @NotBlank String username,
            @NotNull Role role
    ){}

    public record Response(
            long id,
            String name,
            String username,
            Role role
    ){}
}
