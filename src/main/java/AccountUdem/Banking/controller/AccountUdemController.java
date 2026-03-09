package AccountUdem.Banking.controller;

import AccountUdem.Banking.dto.AccountUdemDto;
import AccountUdem.Banking.service.AccountUdemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accountudemorg")
public class AccountUdemController {

    @Autowired
    private AccountUdemService accountUdemService;

    @PostMapping
    public ResponseEntity<AccountUdemDto> createAccountUdem(@RequestBody AccountUdemDto accountUdemDto){
        return new ResponseEntity<>(accountUdemService.createAccountUdem(accountUdemDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountUdemDto> getAccountUdem(@PathVariable Long id) {
        return ResponseEntity.ok(accountUdemService.getAccountUdem(id));
    }

    @GetMapping("/allAccounts")
    public ResponseEntity<List<AccountUdemDto>> getAllAccountUdem(){
        List<AccountUdemDto> accountUdemDtos = accountUdemService.getAllAccountUdem();
        return ResponseEntity.ok(accountUdemDtos);
    }

    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountUdemDto> withdraw(@PathVariable Long id,
                                                   @RequestParam Map<String, Double> amount){
        Double total = amount.get("amount");
        AccountUdemDto accountUdemDto = accountUdemService.withdraw(id, total);

        return ResponseEntity.ok(accountUdemDto);
    }
}
