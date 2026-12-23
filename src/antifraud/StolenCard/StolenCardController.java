package antifraud.StolenCard;

import antifraud.StolenCard.DTO.StolenCardDTO;
import antifraud.validation.ValidCardNumber;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/antifraud/stolencard")
@RequiredArgsConstructor
public class StolenCardController {

    private final StolenCardService service;

    @PostMapping
    public ResponseEntity<StolenCardDTO.Response> save(
            @Valid @RequestBody StolenCardDTO.Request request
            ){
        return ResponseEntity.ok(service.save(request));
    }

    @DeleteMapping("/{number}")
    public ResponseEntity<StolenCardDTO.DeleteResponse> delete(
            @PathVariable @ValidCardNumber String number
    ){
        return ResponseEntity.ok(service.delete(number));
    }

    @GetMapping
    public ResponseEntity<List<StolenCardDTO.Response>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

}
