package net.javaguides.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name="cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=16)  //Numri i kartës duhet të jetë unik, 16 karaktere, nuk mund të jetë null
    private String cardNumber;

    @Column(nullable=false)
    private String cardHolderName; //Emri i pronarit të kartës nuk mund të jetë null

    private LocalDate expiryDate; //datën e skadimit të kartës bankare.

    @ManyToOne //Lidhje many-to-one me llogarinë
    @JoinColumn(name="account_id", nullable=false)
    private Account account;
}
