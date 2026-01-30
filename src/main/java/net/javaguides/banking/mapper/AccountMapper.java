package net.javaguides.banking.mapper;

import net.javaguides.banking.dto.AccountDto;
import net.javaguides.banking.entity.Account;

public class AccountMapper {
                                        //DTO → Entity
    public static Account mapToAccount(AccountDto dto) {
        Account a = new Account();
        a.setId(dto.getId());
        a.setAccountHolderName(dto.getAccountHolderName());
        a.setBalance(dto.getBalance());

        return a;
    }
                                            //Entity → DTO
    //inputi account entity nga db
    public static AccountDto mapToAccountDto(Account a) {
      Long customerId = (a.getCustomer() != null) ? a.getCustomer().getId() : null; // //merr id e customer nese ekziston
       Long bankId = (a.getBank() != null) ? a.getBank().getId() : null;

        return new AccountDto(
                a.getId(),
                a.getAccountHolderName(),
                a.getBalance(),
                customerId,
                bankId
        );
    }
}
//DTO = informacione minimale për API
//Entity = të dhëna komplekse për DB
//Mapper-i është ura midis tyre: konverton objektet pa humbur informacionin kryesor, dhe shmang dërgimin e objektit të plotë të lidhjeve.

//Mapper është një klasë që konverton midis:
//Entity → DTO
//DTO → Entity
//Pa mapper: controller-i duhet të bëjë të gjitha set/get për çdo fushë,