package antifraud.Transaction;

import antifraud.Transaction.DTO.TranscriptionDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class Controller {

    private final TransactionService service;

    @PostMapping("/api/antifraud/transaction")
    public ResponseEntity<TranscriptionDto.Response> postTransaction(
            @Valid @RequestBody TranscriptionDto.Request request
    ){
        return ResponseEntity.ok(service.verification(request));
    }

    @PostMapping("/actuator/shutdown")
    public void shutdown (){
        shutdown();
    }

}
