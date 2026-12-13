package antifraud.authorization;

import antifraud.config.Role;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;

@Entity
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    @Column(nullable = false)
    private boolean locked;

    private boolean determineInitialLockStatus(Role role){
        return role != Role.ADMINISTRATOR;
    }

    public UserEntity(){}

    public UserEntity(
            String name,
            String username,
            String password,
            Role role
    ){
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
        this.locked = determineInitialLockStatus(role);
    }
}
