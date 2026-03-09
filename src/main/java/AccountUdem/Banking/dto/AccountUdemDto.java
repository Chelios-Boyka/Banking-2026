package AccountUdem.Banking.dto;

public record AccountUdemDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        Double balance
) {
}
