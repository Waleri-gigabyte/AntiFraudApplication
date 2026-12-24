package antifraud.transaction.limits;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionLimitsRepository extends JpaRepository<TransactionLimitsEntity, Long> {

}
