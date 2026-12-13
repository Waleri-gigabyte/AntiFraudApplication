package antifraud.authorization.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class AccessDto {

    private AccessDto() {}

    public enum Operation {
        UNLOCK,
        LOCK
    }

    public record Request(
            @NotBlank String username,
            @NotNull Operation operation
    ) {}

    public record Response(
            String status
    ) {}
}
