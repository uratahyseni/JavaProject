package net.javaguides.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data  //krijon automatikisht getters and setters
@AllArgsConstructor //krijon një konstruktor që merr të gjitha fushat si parametra.
public class AccountDto {
    private Long id;
    private String accountHolderName;
    private double balance;

    private Long customerId;
    private Long bankId;
}

//DTO përdoret për të transferuar të dhëna midis serverit dhe klientit