package antifraud.authorization;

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

    public UserEntity(){}

    public UserEntity(
            String name,
            String username,
            String password
    ){
        this.name = name;
        this.username = username;
        this.password = password;
    }

}
