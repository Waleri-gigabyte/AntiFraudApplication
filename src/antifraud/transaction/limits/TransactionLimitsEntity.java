package antifraud.transaction.limits;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class TransactionLimitsEntity {
    @Id
    private Long id = 1L;
    private long currentMaxAllowed;
    private long currentMaxManual;

    public TransactionLimitsEntity(
            long currentMaxAllowed,
            long currentMaxManual
    ){
        this.currentMaxAllowed = currentMaxAllowed;
        this.currentMaxManual = currentMaxManual;
    }
}
