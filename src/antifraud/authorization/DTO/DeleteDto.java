package antifraud.authorization.DTO;

public final class DeleteDto {

    public record Response(
            String username,
            String status
    ){}
}
