package antifraud.authorization;

import antifraud.authorization.DTO.AccessDto;
import antifraud.authorization.DTO.DeleteDto;
import antifraud.authorization.DTO.RoleDto;
import antifraud.authorization.DTO.UserDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/api/auth/user")
    public ResponseEntity<UserDto.Response> addUser (
            @Valid @RequestBody UserDto.Request request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.save(request));
    }

    @GetMapping("/api/auth/list")
    public ResponseEntity<List<UserDto.Response>> getAll (){
        return ResponseEntity.ok(userService.getAll());
    }

    @PutMapping("/api/auth/access")
    public ResponseEntity<AccessDto.Response> access(
            @Valid @RequestBody AccessDto.Request request
    ){
        return ResponseEntity.ok(userService.accessChange(request));
    }

    @PutMapping("/api/auth/role")
    public ResponseEntity<RoleDto.Response> role(
            @Valid @RequestBody RoleDto.Request request
    ){
        return ResponseEntity.ok(userService.roelChange(request));
    }

    @DeleteMapping("/api/auth/user/{username}")
    public ResponseEntity<DeleteDto.Response> deleteUser(
            @PathVariable String username
    ){
        return ResponseEntity.ok(userService.deleteUser(username));
    }
}
