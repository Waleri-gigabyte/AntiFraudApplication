package antifraud.transaction.limits;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Getter
@RequiredArgsConstructor
public class TransactionLimits {

    private final TransactionLimitsRepository repository;

    private long currentMaxAllowed;
    private long currentMaxManual;

    @PostConstruct
    public void init() {
        TransactionLimitsEntity entity = repository.findById(1L)
                .orElseGet(() -> repository.save(
                        new TransactionLimitsEntity(200, 1500)
                ));

        currentMaxAllowed = entity.getCurrentMaxAllowed();
        currentMaxManual = entity.getCurrentMaxManual();
    }

    public void saveLimits() {
        repository.save(new TransactionLimitsEntity(
                currentMaxAllowed,
                currentMaxManual
        ));
    }

    public void increaseAllowed(long valueFromTransaction){
        currentMaxAllowed = (long) Math.ceil(0.8 * currentMaxAllowed + 0.2 * valueFromTransaction);
    }

    public void decreaseAllowed (long valueFromTransaction){
        currentMaxAllowed = (long) Math.ceil(0.8 * currentMaxAllowed - 0.2 * valueFromTransaction);
    }

    public void increaseManual(long valueFromTransaction){
        currentMaxManual = (long) Math.ceil(0.8 * currentMaxManual + 0.2 * valueFromTransaction);
    }

    public void decreaseManual(long valueFromTransaction){
        currentMaxManual = (long) Math.ceil(0.8 * currentMaxManual - 0.2 * valueFromTransaction);
    }

}
