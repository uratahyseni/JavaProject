package net.javaguides.banking.controller;

import net.javaguides.banking.dto.CardDto;
import net.javaguides.banking.service.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService){
        this.cardService = cardService;
    }

    @PostMapping //krijon karte te re dh ekthen objektin e krijuar
    public ResponseEntity<CardDto> create(@RequestBody CardDto dto){
        return ResponseEntity.ok(cardService.create(dto));
    }

    @GetMapping("/account/{accountId}") //merr te gjitha kartat e nje llogarie
    public ResponseEntity<List<CardDto>> getByAccount(@PathVariable Long accountId){
        return ResponseEntity.ok(cardService.getByAccountId(accountId));
    }

    @DeleteMapping("/{id}") //fshin karte sipas id
    public ResponseEntity<String> delete(@PathVariable Long id){
        cardService.delete(id);
        return ResponseEntity.ok("Card deleted");
    }
}


//pathvariable - GET, DELETE, PUT)
//requestbody- (POST, PUT)

//Pra, PathVariable është për të marrë ID ose ndonjë parametër nga URL,
// ndërsa RequestBody është për të marrë të dhëna JSON që po dërgojmë.