package antifraud.StolenCard.DTO;

import antifraud.validation.ValidCardNumber;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class StolenCardDTO {

    public record Request(
            @NotBlank @ValidCardNumber String number
    ){}

    public record Response(
           @NotNull Long id,
           @NotBlank String number
    ){}

    public record DeleteResponse(
            String status
    ) {}
}
