package antifraud.authorization;

import antifraud.authorization.DTO.UserRequest;
import antifraud.authorization.DTO.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/api/auth/user")
    public ResponseEntity<UserResponse> addUser (
            @Valid @RequestBody UserRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.save(request));
    }

    @GetMapping("/api/auth/list")
    public ResponseEntity<List<UserResponse>> getAll (){
        return ResponseEntity.ok(userService.getAll());
    }

    @DeleteMapping("/api/auth/user/{username}")
    public ResponseEntity<UserService.DeleteResponse> deleteUser(
            @PathVariable String username
    ){
        return ResponseEntity.ok(userService.deleteUser(username));
    }
}
