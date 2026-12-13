package antifraud.authorization;

import antifraud.authorization.DTO.AccessDto;
import antifraud.authorization.DTO.DeleteDto;
import antifraud.authorization.DTO.RoleDto;
import antifraud.authorization.DTO.UserDto;
import antifraud.config.Role;
import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private Role determineInitialRole(){
        if(!userRepository.existsByIdIsNotNull()){
            return Role.ADMINISTRATOR;
        }
        return Role.MERCHANT;
    }
    private UserEntity findUserOrThrow(String username){
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND));
    }
    private void validateNotAdministrator(@Nonnull UserEntity user){
        if (user.getRole().equals(Role.ADMINISTRATOR)){
            throw new ResponseStatusException(BAD_REQUEST);
        }
    }

    public UserDto.Response save(UserDto.Request request){
        if (userRepository.existsByUsername(request.username())){
            throw new ResponseStatusException(CONFLICT);
        }
        UserEntity user = userRepository.save(new UserEntity(
                request.name(),
                request.username(),
                passwordEncoder.encode(request.password()),
                determineInitialRole()
        ));
        return new UserDto.Response(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getRole().toString()
        );
    }

    public List<UserDto.Response> getAll() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserDto.Response(
                        u.getId(),
                        u.getName(),
                        u.getUsername(),
                        u.getRole().toString()
                ))
                .toList();
    }

    @Transactional
    public DeleteDto.Response deleteUser(String username){
        long deleted = userRepository.deleteByUsername(username);
        if (deleted == 0) {
            throw new ResponseStatusException(NOT_FOUND);
        }
        return new DeleteDto.Response(username, "Deleted successfully!");
    }
    @Transactional
    public RoleDto.Response roelChange(RoleDto.Request request){
        UserEntity user = findUserOrThrow(request.username());
        validateNotAdministrator(user);
        Role role = request.role();
        if (role == Role.ADMINISTRATOR){
            throw new ResponseStatusException(BAD_REQUEST);
        }
        if (role == user.getRole()){
            throw new ResponseStatusException(CONFLICT);
        }
        user.setRole(role);
        return new RoleDto.Response(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getRole()
        );
    }

    @Transactional
    public AccessDto.Response accessChange(AccessDto.Request request){
        UserEntity user = findUserOrThrow(request.username());
        validateNotAdministrator(user);
        boolean locked = request.operation() == AccessDto.Operation.LOCK;
        user.setLocked(locked);
        String status = locked ? " locked!" : " unlocked!";
        return new AccessDto.Response("User " + request.username() + status);
    }
}
