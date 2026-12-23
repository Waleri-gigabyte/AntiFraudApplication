package antifraud.authorization.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class UserDto {

    public record Request(
            @NotBlank String name,
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record Response(
            @NotNull Long id,
            @NotBlank String name,
            @NotBlank String username,
            @NotBlank String role
    ) {}

    public record Delete(
            String username,
            String status
    ){}

}
