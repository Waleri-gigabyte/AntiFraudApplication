package antifraud.Transaction;

import antifraud.StolenCard.StolenCardRepository;
import antifraud.Suspiciousip.SuspiciousRepository;
import antifraud.Transaction.DTO.TranscriptionDto;
import antifraud.Transaction.DTO.TranscriptionDto.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final StolenCardRepository stolenCardRepository;
    private final SuspiciousRepository suspiciousRepository;

    private TranscriptionDto.Result checkAmount(Long amount){
        if (amount <= 200){
            return TranscriptionDto.Result.ALLOWED;
        } else if (amount <= 1500) {
            return TranscriptionDto.Result.MANUAL_PROCESSING;
        } else {
            return TranscriptionDto.Result.PROHIBITED;
        }
    }

    private TranscriptionDto.Result checkIp(String ip){
        if(suspiciousRepository.existsByIp(ip)) return TranscriptionDto.Result.PROHIBITED;
        return TranscriptionDto.Result.ALLOWED;
    }

    private TranscriptionDto.Result checkCard(String number){
        if (stolenCardRepository.existsByNumber(number)) return TranscriptionDto.Result.PROHIBITED;
        return TranscriptionDto.Result.ALLOWED;
    }

    public TranscriptionDto.Response verification(TranscriptionDto.Request request){
        List<String> info = new ArrayList<>();
        Result amount = checkAmount(request.amount());
        Result ip = checkIp(request.ip());
        Result card = checkCard(request.number());


        Result result = Stream.of(amount, ip, card)
                .max(Comparator.comparingInt(Result::getPriority))
                .orElseThrow();

        if (result == Result.ALLOWED) {
            return new TranscriptionDto.Response(result, "none");
        }

        if (amount == result) info.add("amount");
        if (ip == result) info.add("ip");
        if (card == result) info.add("card-number");
        info.sort(Comparator.naturalOrder());

        return new TranscriptionDto.Response(result, String.join(", ", info));

    }

}
