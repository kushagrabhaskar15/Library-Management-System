package com.kushagraBhaskar.Library.Management.System.Entitiy;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long FineId;

    @OneToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

    private BigDecimal Amount;
    private boolean paid;
    private LocalDateTime calculatedAt;
}
