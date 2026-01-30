package net.javaguides.banking.mapper;

import net.javaguides.banking.dto.TransactionDto;
import net.javaguides.banking.entity.Transaction;

public class TransactionMapper {

    public static TransactionDto mapToTransactionDto(Transaction t){
        return new TransactionDto(
                t.getId(),
                t.getAmount(),
                t.getType(),
                t.getDate(),
                t.getAccount().getId()
        );
    }
}
//Transaction entity → TransactionDto.


//Nuk ka metodë DTO → Entity, sepse zakonisht transaksionet krijohen nga serveri/logjika e biznesit, jo nga klienti.



//DTO → Entity Përdoret kur marrim të dhëna nga klienti (p.sh. POST, PUT) dhe duam t’i ruajmë në DB.
//Entity → DTO Përdoret kur marrim të dhëna nga DB dhe duam t’i dërgojmë tek klienti në format JSON.