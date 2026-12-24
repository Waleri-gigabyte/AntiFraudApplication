package antifraud.suspiciousIp;

import antifraud.suspiciousIp.DTO.SuspiciousDto;
import antifraud.validation.ValidIp;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/antifraud/suspicious-ip")
@RequiredArgsConstructor
public class SuspiciousController {

    private final SuspiciousService suspiciousService;

    @PostMapping
    public ResponseEntity<SuspiciousDto.Response> save(
            @Valid @RequestBody SuspiciousDto.Request request
            ){
        return ResponseEntity.ok(suspiciousService.save(request));
    }

    @DeleteMapping("/{ip}")
    public ResponseEntity<SuspiciousDto.DeleteResponse> delete(
            @PathVariable @ValidIp String ip
    ){
        return ResponseEntity.ok(suspiciousService.delete(ip));
    }

    @GetMapping
    public ResponseEntity<List<SuspiciousDto.Response>> getAll(){
        return ResponseEntity.ok(suspiciousService.getAll());
    }
}
