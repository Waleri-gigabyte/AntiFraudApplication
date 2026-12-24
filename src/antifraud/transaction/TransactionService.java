package antifraud.transaction;

import antifraud.stolenCard.StolenCardRepository;
import antifraud.suspiciousIp.SuspiciousRepository;
import antifraud.transaction.DTO.TranscriptionDto;
import antifraud.transaction.DTO.TranscriptionDto.Result;
import antifraud.transaction.limits.TransactionLimits;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.Arrays.stream;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final StolenCardRepository stolenCardRepository;
    private final SuspiciousRepository suspiciousRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionLimits limits;

    private Result checkAmount(Long amount){
        if (amount <= limits.getCurrentMaxAllowed()){
            return TranscriptionDto.Result.ALLOWED;
        } else if (amount <= limits.getCurrentMaxManual()) {
            return TranscriptionDto.Result.MANUAL_PROCESSING;
        } else {
            return TranscriptionDto.Result.PROHIBITED;
        }
    }

    private Result checkIp(String ip){
        if(suspiciousRepository.existsByIp(ip)) return TranscriptionDto.Result.PROHIBITED;
        return TranscriptionDto.Result.ALLOWED;
    }

    private Result checkCard(String number){
        if (stolenCardRepository.existsByNumber(number)) return TranscriptionDto.Result.PROHIBITED;
        return TranscriptionDto.Result.ALLOWED;
    }

    private Result checkUniqueRegion(TranscriptionDto.Request request){
        LocalDateTime now = request.date();
        LocalDateTime hourAgo = now.minusHours(1);
        long count = transactionRepository.countUniqueRegions(
                request.number(),
                hourAgo,
                now,
                request.region()
        );
        if (count == 2) return Result.MANUAL_PROCESSING;
        if (count > 2) return Result.PROHIBITED;
        return Result.ALLOWED;
    }

    private Result checkUniqueIp(TranscriptionDto.Request request){
        LocalDateTime now = request.date();
        LocalDateTime hourAgo = now.minusHours(1);
        long count = transactionRepository.countUniqueIp(
                request.number(),
                hourAgo,
                now,
                request.ip()
        );
        if (count == 2) return Result.MANUAL_PROCESSING;
        if (count > 2) return Result.PROHIBITED;
        return Result.ALLOWED;
    }

    private void saveToRepository(TranscriptionDto.Request request, Result result){
        Transaction transaction = new Transaction(
                request.amount(),
                request.ip(),
                request.number(),
                request.region(),
                request.date(),
                result
        );
        transactionRepository.save(transaction);
    }

    private TranscriptionDto.Transaction convertToDto(Transaction transaction){
        return TranscriptionDto.Transaction.builder()
                .transactionId(transaction.getId())
                .amount(transaction.getAmount())
                .ip(transaction.getIp())
                .number(transaction.getNumber())
                .region(transaction.getRegion().name())
                .date(transaction.getDate())
                .result(transaction.getResult().name())
                .feedback(transaction.getFeedback() == null ? "" : transaction.getFeedback().name())
                .build();
    }

    public TranscriptionDto.Response verification(TranscriptionDto.Request request){
        Map<String, Result> checks = Map.of(
                "amount", checkAmount(request.amount()),
                "card-number", checkCard(request.number()),
                "ip", checkIp(request.ip()),
                "ip-correlation", checkUniqueIp(request),
                "region-correlation", checkUniqueRegion(request)
        );

        Result result = checks.values().stream()
                .max(Comparator.comparingInt(Result::getPriority))
                .orElseThrow();

        saveToRepository(request,result);

        if (result == Result.ALLOWED) {
            return new TranscriptionDto.Response(result, "none");
        }

        List<String> info = checks.entrySet().stream()
                .filter(r -> r.getValue() == result)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();


        return new TranscriptionDto.Response(result, String.join(", ", info));

    }

    public List<TranscriptionDto.Transaction> getAllHistory(){
        List<Transaction> transactions = transactionRepository.findAllByOrderByIdAsc();
        return transactions.stream()
                .map(this::convertToDto)
                .toList();
    }

    public List<TranscriptionDto.Transaction> getAllHistoryByNumber(String number){
        List<Transaction> transactions = transactionRepository.findAllByNumberOrderByIdAsc(number);
        if (transactions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return transactions.stream()
                .map(this::convertToDto)
                .toList();
    }
}
