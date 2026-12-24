package antifraud.suspiciousIp.DTO;

import antifraud.validation.ValidIp;
import jakarta.validation.constraints.NotBlank;

public final class SuspiciousDto {

    public record Request(
        @NotBlank @ValidIp String ip
    ){}

    public record Response(
        Long id,
        String ip
    ){}

    public record DeleteResponse(
            String status
    ){}
}
