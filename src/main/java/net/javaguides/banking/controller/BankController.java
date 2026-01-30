package net.javaguides.banking.controller;

import net.javaguides.banking.dto.BankDto;
import net.javaguides.banking.service.BankService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  //për menaxhimin e bankave
@RequestMapping("/api/banks")
public class BankController {

    private final BankService bankService; //për logjikën e biznesit.

    public BankController(BankService bankService){
        this.bankService = bankService;
    }

    @PostMapping   //krijon banke te re
    public ResponseEntity<BankDto> create(@RequestBody BankDto dto){
        return ResponseEntity.ok(bankService.create(dto));
    }

    @GetMapping("/{id}") //merr banke sipas id
    public ResponseEntity<BankDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(bankService.getById(id));
    }

    @GetMapping //mer te gjitha bankat ne JSON
    public ResponseEntity<List<BankDto>> getAll(){
        return ResponseEntity.ok(bankService.getAll());
    }

    @DeleteMapping("/{id}") //fshin nje banke sipas id
    public ResponseEntity<String> delete(@PathVariable Long id){
        bankService.delete(id);
        return ResponseEntity.ok("Bank deleted");
    }
}

//ResponseEntity → na jep kontroll të plotë mbi çfarë kthejmë tek klienti: body + status + headers.
