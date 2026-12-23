package antifraud.Transaction.DTO;

import antifraud.validation.ValidCardNumber;
import antifraud.validation.ValidIp;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TranscriptionDto {

    public enum Result{
        ALLOWED(1),
        MANUAL_PROCESSING(2),
        PROHIBITED(3);

        private final int priority;

        Result(int priority) {
            this.priority = priority;
        }

        public int getPriority() {
            return priority;
        }
    }

    public enum Region{
        EAP,
        ECA,
        HIC,
        LAC,
        MENA,
        SA,
        SSA
    }

    public record Request(
            @NotNull @Min(1) Long amount,
            @ValidIp String ip,
            @ValidCardNumber String number,
            @NotNull Region region,
            @NotNull LocalDateTime date
    ){}

    public record Response(
            Result result,
            String info
    ){}

}
