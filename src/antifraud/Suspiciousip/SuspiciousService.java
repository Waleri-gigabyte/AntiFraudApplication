package antifraud.Suspiciousip;

import antifraud.Suspiciousip.DTO.SuspiciousDto;
import antifraud.authorization.DTO.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Service
@RequiredArgsConstructor
public class SuspiciousService {

    private final SuspiciousRepository suspiciousRepository;


    public SuspiciousDto.Response save(SuspiciousDto.Request request){
        if (suspiciousRepository.existsByIp((request.ip()))){
            throw new ResponseStatusException(CONFLICT);
        }
        SuspiciousIp ip = suspiciousRepository.save(new SuspiciousIp(request.ip()));
        return new SuspiciousDto.Response(
                ip.getId(),
                ip.getIp()
        );
    }

    @Transactional
    public SuspiciousDto.DeleteResponse delete(String ip){
        long deleted = suspiciousRepository.deleteByIp(ip);
        if (deleted == 0) {
            throw new ResponseStatusException(NOT_FOUND);
        }
        return new SuspiciousDto.DeleteResponse ( "IP " + ip + " successfully removed!");
    }

    public List<SuspiciousDto.Response> getAll(){
        return suspiciousRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(SuspiciousIp::getId))
                .map(s -> new SuspiciousDto.Response(
                        s.getId(),
                        s.getIp()
                ))
                .toList();
    }




}
