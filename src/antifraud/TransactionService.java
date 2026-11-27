package antifraud;

import antifraud.DTO.Result;
import antifraud.DTO.TransactionRequest;
import antifraud.DTO.TransactionResponse;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public TransactionResponse verification(TransactionRequest request){

        Long amount = request.amount();
        if (amount <= 200L){
           return new TransactionResponse(Result.ALLOWED);
        } else if (amount <= 1500) {
            return new TransactionResponse(Result.MANUAL_PROCESSING);
        } else {
            return new TransactionResponse(Result.PROHIBITED);
        }
    }
}
