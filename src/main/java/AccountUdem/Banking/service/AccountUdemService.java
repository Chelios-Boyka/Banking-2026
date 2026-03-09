package AccountUdem.Banking.service;

import AccountUdem.Banking.dto.AccountUdemDto;

import java.util.List;

public interface AccountUdemService {

    AccountUdemDto createAccountUdem(AccountUdemDto accountUdemDto);

    AccountUdemDto getAccountUdem(Long id);

    List<AccountUdemDto> getAllAccountUdem();

    AccountUdemDto withdraw(Long id, Double amount);
}
