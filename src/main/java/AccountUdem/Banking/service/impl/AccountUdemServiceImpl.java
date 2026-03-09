package AccountUdem.Banking.service.impl;

import AccountUdem.Banking.dto.AccountUdemDto;
import AccountUdem.Banking.entity.AccountUdem;
import AccountUdem.Banking.mapper.AccountUdemMapper;
import AccountUdem.Banking.repository.AccountUdemRepository;
import AccountUdem.Banking.service.AccountUdemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountUdemServiceImpl implements AccountUdemService {

    @Autowired
    private AccountUdemRepository accountUdemRepository;


    @Override
    public AccountUdemDto createAccountUdem(AccountUdemDto accountUdemDto) {
        AccountUdem accountUdem = AccountUdemMapper.toAccountUdem(accountUdemDto);
        AccountUdem savedAccountUdem = accountUdemRepository.save(accountUdem);

        return AccountUdemMapper.toAccountUdemDto(savedAccountUdem);
    }

    @Override
    public AccountUdemDto getAccountUdem(Long id) {
        AccountUdem accountUdem = accountUdemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id no encontrada, wey!"));

        return AccountUdemMapper.toAccountUdemDto(accountUdem);
    }

    @Override
    public List<AccountUdemDto> getAllAccountUdem() {
        List<AccountUdem> accountUdems = accountUdemRepository.findAll();

        return accountUdems
                .stream()
                .map(s -> AccountUdemMapper.toAccountUdemDto(s))
                .collect(Collectors.toList());
    }

    @Override
    public AccountUdemDto withdraw(Long id, Double amount) {
        AccountUdem accountUdem = accountUdemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id no encontrada, wey!"));

        Double total = accountUdem.getBalance() + amount;
        accountUdem.setBalance(total);

        return AccountUdemMapper.toAccountUdemDto(accountUdem);
    }
}
