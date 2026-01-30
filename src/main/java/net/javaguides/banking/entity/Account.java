package net.javaguides.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="accounts") //emrin e tabeles
@Entity
public class Account {

    @Id  //fushen qe eshte primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)//ID gjenerohet automatikisht nga DB
    private Long id;

    @Column(name = "account_holder_name", nullable=false) //Specifikon emrin e kolonës dhe nuk lejon vlera null
    private String accountHolderName;

    private double balance;

    @ManyToOne
    @JoinColumn(name="customer_id", nullable=true) //Kolona që mban ID e klientit (customer)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name="bank_id", nullable=true) //Kolona që mban ID e bankës
    private Bank bank;
}
//Tregon që kjo klasë është një entitet JPA (tabelë në DB)
//entity që përfaqëson një llogari bankare në DB, lidhet me Customer dhe Bank, ka ID, emër pronari dhe bilanc.