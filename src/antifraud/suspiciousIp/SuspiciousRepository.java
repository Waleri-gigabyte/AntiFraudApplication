package antifraud.suspiciousIp;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SuspiciousRepository extends JpaRepository<SuspiciousIp,Long> {

    long deleteByIp(String ip);

    boolean existsByIp(String ip);
}
