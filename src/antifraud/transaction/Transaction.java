package antifraud.transaction;

import antifraud.transaction.DTO.TranscriptionDto.Result;
import antifraud.transaction.DTO.TranscriptionDto.Region;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(indexes = {
        @Index(
                name = "idx_number_date",
                columnList = "number, date"
        )
})
@Getter
@Setter
@NoArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long amount;
    private String ip;
    private String number;
    @Enumerated(EnumType.STRING)
    private Region region;
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    private Result result;
    @Enumerated(EnumType.STRING)
    private Result feedback;

    public Transaction(
            Long amount,
            String ip,
            String number,
            Region region,
            LocalDateTime date,
            Result result
    ){
        this.amount = amount;
        this.ip = ip;
        this.number = number;
        this.region = region;
        this.date = date;
        this.result = result;
    }
}
