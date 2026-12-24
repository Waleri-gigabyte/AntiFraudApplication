package antifraud.transaction;

import antifraud.transaction.DTO.TranscriptionDto.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
        SELECT COUNT(DISTINCT t.region)
        FROM Transaction t
        WHERE t.number = :number
        AND t.date BETWEEN :start AND :end
        AND t.region <> :region
    """)
    long countUniqueRegions(
            @Param("number") String number,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("region") Region region
    );

    @Query("""
        SELECT COUNT(DISTINCT t.ip)
        FROM Transaction t
        WHERE t.number = :number
        AND t.date BETWEEN :start AND :end
        AND t.ip <> :ip
    """)
    long countUniqueIp(
            @Param("number") String number,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("ip") String ip
    );
    
    List<Transaction> findAllByOrderByIdAsc();

    List<Transaction> findAllByNumberOrderByIdAsc(String number);
}
