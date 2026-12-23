package antifraud.Suspiciousip;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SuspiciousRepository extends JpaRepository<SuspiciousIp,Long> {

    long deleteByIp(String ip);

    boolean existsByIp(String ip);
}
