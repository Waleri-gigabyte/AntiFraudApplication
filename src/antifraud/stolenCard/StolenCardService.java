package antifraud.stolenCard;

import antifraud.stolenCard.DTO.StolenCardDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class StolenCardService {

    private final StolenCardRepository repository;

    public StolenCardDTO.Response save(StolenCardDTO.Request request){
        if (repository.existsByNumber((request.number()))){
            throw new ResponseStatusException(CONFLICT);
        }
        StolenCard card = repository.save(new StolenCard(request.number()));
        return new StolenCardDTO.Response(
                card.getId(),
                card.getNumber()
        );
    }

    @Transactional
    public StolenCardDTO.DeleteResponse delete(String number){
        long deleted = repository.deleteByNumber(number);
        if (deleted == 0) {
            throw new ResponseStatusException(NOT_FOUND);
        }
        return new StolenCardDTO.DeleteResponse( "Card " + number + " successfully removed!");
    }

    public List<StolenCardDTO.Response> getAll(){
        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(StolenCard::getId))
                .map(s -> new StolenCardDTO.Response(
                        s.getId(),
                        s.getNumber()
                ))
                .toList();
    }


}
