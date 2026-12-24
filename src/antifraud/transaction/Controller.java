package antifraud.transaction;

import antifraud.transaction.DTO.TranscriptionDto;
import antifraud.transaction.DTO.TranscriptionDto.RequestFeedback;
import antifraud.transaction.limits.FeedbackService;
import antifraud.validation.ValidCardNumber;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/antifraud")
public class Controller {

    private final TransactionService service;
    private final FeedbackService feedbackService;

    @PostMapping("/transaction")
    public ResponseEntity<TranscriptionDto.Response> postTransaction(
            @Valid @RequestBody TranscriptionDto.Request request
    ){
        return ResponseEntity.ok(service.verification(request));
    }

    @PutMapping("/transaction")
    public ResponseEntity<TranscriptionDto.Transaction> putFeedback(
            @Valid @RequestBody RequestFeedback request
    ){
        return ResponseEntity.ok(feedbackService.addFeedback(request));
    }

    @GetMapping("/history")
    public ResponseEntity<List<TranscriptionDto.Transaction>> allHistory(){
        return ResponseEntity.ok(service.getAllHistory());
    }

    @GetMapping("/history/{number}")
    public ResponseEntity<List<TranscriptionDto.Transaction>> allHistoryByNumber(
            @PathVariable @ValidCardNumber String number
    ){
        return ResponseEntity.ok(service.getAllHistoryByNumber(number));
    }


    @PostMapping("/actuator/shutdown")
    public void shutdown (){
        shutdown();
    }

}
