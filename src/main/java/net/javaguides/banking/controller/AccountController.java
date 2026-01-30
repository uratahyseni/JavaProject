package net.javaguides.banking.controller;


import net.javaguides.banking.dto.AccountDto;
import net.javaguides.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController    //perpunon kerkesa HTTP dhe kthen pergjigje JSON
@RequestMapping("/api/accounts")  //vendos url baze per te gjitha endpointet e controllerit
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }


    @PostMapping //Kërkesë HTTP POST, përdoret për të krijuar një resurs të ri.
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto) {
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }
// @RequestBody → Marrim të dhënat JSON të llogarisë dhe i lidhim me AccountDto.
//• accountService.createAccount(accountDto) → Thirr shërbimin për të krijuar
//llogarinë.
//• ResponseEntity → Kthehet përgjigje me status HTTP 201 (CREATED) që tregon se
//resursi u krijua me sukses.

    @GetMapping("/{id}")  //Merr Llogari sipas ID
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id) { //@PathVariable → Merr vlerën nga URL dhe e vendos në parametrin e metodës.
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);

    }//Ky metodë merr një ID llogarie dhe një shumë, i shton paratë në llogari dhe kthen llogarinë e përditësuar me status 200 OK.



    @PutMapping("/{id}/deposit")  //put per update
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id,
                                             @RequestBody Map<String,Double> request) {

         Double amount = request.get("amount");
         AccountDto accountDto = accountService.deposit(id,amount);
         return ResponseEntity.ok(accountDto);
    } //Ky endpoint shton para në një llogari ekzistuese dhe kthen llogarinë e përditësuar me sukses.


    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,
                                               @RequestBody Map<String,Double> request) {
        double amount = request.get("amount");
        AccountDto accountDto = accountService.withdraw(id,amount);
        return ResponseEntity.ok(accountDto);
    } //tërheq një shumë nga një llogari ekzistuese dhe kthen



    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
  } //merr të gjitha llogaritë ekzistuese


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account deleted");
    }//fshin një llogari ekzistuese dhe kthen mesazh konfirmimi me sukses

}
