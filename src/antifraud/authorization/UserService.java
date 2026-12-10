package antifraud.authorization;

import antifraud.authorization.DTO.UserRequest;
import antifraud.authorization.DTO.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public record DeleteResponse(String username, String status){}

    public UserResponse save (UserRequest request){
        if (userRepository.existsByUsername(request.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
        UserEntity user = userRepository.save(new UserEntity(
                request.name(),
                request.username(),
                passwordEncoder.encode(request.password())
        ));
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername()
        );
    }

    public List<UserResponse> getAll () {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(
                        u.getId(),
                        u.getName(),
                        u.getUsername()
                ))
                .toList();
    }

    @Transactional
    public DeleteResponse deleteUser (String username){
        long deleted = userRepository.deleteByUsername(username);
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return new DeleteResponse(username, "Deleted successfully!");
    }
}
