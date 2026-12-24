package antifraud.transaction.limits;

import antifraud.transaction.DTO.TranscriptionDto;
import antifraud.transaction.DTO.TranscriptionDto.Result;
import antifraud.transaction.Transaction;
import antifraud.transaction.DTO.TranscriptionDto.RequestFeedback;
import antifraud.transaction.TransactionRepository;
import antifraud.transaction.limits.command.DecreaseAllowedCommand;
import antifraud.transaction.limits.command.DecreaseManualCommand;
import antifraud.transaction.limits.command.IncreaseAllowedCommand;
import antifraud.transaction.limits.command.IncreaseManualCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final LimitCommandExecutor executor;
    private final TransactionRepository repository;
    private final TransactionLimits limits;
    private final TransactionLimitsRepository transactionLimitsRepository;

    private void changeLimitsOrThrowException(Result result, Result feedback, long amount){
        if (result == feedback) {
            throw new ResponseStatusException(
                    HttpStatus.UNPROCESSABLE_ENTITY
            );
        }
        if (result == Result.ALLOWED){
            if (feedback == Result.MANUAL_PROCESSING){
                executor.execute(new DecreaseAllowedCommand(limits, amount));
            } else if ( feedback == Result.PROHIBITED){
                executor.execute(new DecreaseAllowedCommand(limits, amount));
                executor.execute(new DecreaseManualCommand(limits, amount));
            }
        } else if (result == Result.MANUAL_PROCESSING) {
            if (feedback == Result.ALLOWED){
                executor.execute(new IncreaseAllowedCommand(limits, amount));
            } else if (feedback == Result.PROHIBITED) {
                executor.execute(new DecreaseManualCommand(limits, amount));
            }
        } else if (result == Result.PROHIBITED){
            if (feedback == Result.ALLOWED){
                executor.execute(new IncreaseAllowedCommand(limits, amount));
                executor.execute(new IncreaseManualCommand(limits, amount));
            } else if (feedback == Result.MANUAL_PROCESSING) {
                executor.execute(new IncreaseManualCommand(limits, amount));
            }
        }
        limits.saveLimits();
    }

    public TranscriptionDto.Transaction addFeedback(RequestFeedback request){
        Transaction transaction = repository
                .findById(request.transactionId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND
                ));
        if (transaction.getFeedback() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        Result result = transaction.getResult();
        Result feedback = request.feedback();
        changeLimitsOrThrowException(result, feedback, transaction.getAmount());
        transaction.setFeedback(feedback);
        repository.save(transaction);

        return TranscriptionDto.Transaction.builder()
                .transactionId(transaction.getId())
                .amount(transaction.getAmount())
                .ip(transaction.getIp())
                .number(transaction.getNumber())
                .region(transaction.getRegion().name())
                .date(transaction.getDate())
                .result(transaction.getResult().name())
                .feedback(transaction.getFeedback().name())
                .build();
    }
}
