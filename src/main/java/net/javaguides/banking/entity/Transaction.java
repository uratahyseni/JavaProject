package net.javaguides.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name="transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private TransactionType type;

    @Column(nullable=false)
    private LocalDateTime date;

    @ManyToOne //Shumë transaksione mund të lidhen me një llogari
    @JoinColumn(name="account_id", nullable=false)
    private Account account; //Kjo fushë ruan lidhjen me llogarinë për çdo transaksion
}
