package AccountUdem.Banking.mapper;

import AccountUdem.Banking.dto.AccountUdemDto;
import AccountUdem.Banking.entity.AccountUdem;

public class AccountUdemMapper {

    public static AccountUdem toAccountUdem(AccountUdemDto accountUdemDto) {
        AccountUdem accountUdem = new AccountUdem(
                accountUdemDto.id(),
                accountUdemDto.firstName(),
                accountUdemDto.lastName(),
                accountUdemDto.balance(),
                accountUdemDto.email()
        );
        return accountUdem;
    }

    public static AccountUdemDto toAccountUdemDto(AccountUdem accountUdem) {
        AccountUdemDto accountUdemDto = new AccountUdemDto(
                accountUdem.getId(),
                accountUdem.getFirstName(),
                accountUdem.getLastName(),
                accountUdem.getEmail(),
                accountUdem.getBalance()
        );
        return accountUdemDto;
    }

}
