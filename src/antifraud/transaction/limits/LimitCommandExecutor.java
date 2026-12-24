package antifraud.transaction.limits;

import antifraud.transaction.limits.command.LimitCommand;
import org.springframework.stereotype.Component;

@Component
public class LimitCommandExecutor {

    private LimitCommand command;

    public void execute(LimitCommand command){
        command.execute();
    }
}
