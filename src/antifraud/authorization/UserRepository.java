package antifraud.authorization;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    boolean existsByUsername(String username);
    boolean existsByIdIsNotNull();

    long deleteByUsername(String username);

    Optional <UserEntity> findByUsername(String username);


}
