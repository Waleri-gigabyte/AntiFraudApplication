package antifraud.transaction.limits.command;

import antifraud.transaction.limits.TransactionLimits;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

public class IncreaseManualCommand implements LimitCommand{
    private final TransactionLimits limits;
    private final long amount;

    @Override
    public void execute() {
        limits.increaseManual(amount);
    }
}
