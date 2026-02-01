package com.kushagraBhaskar.Library.Management.System.Dtos.FineDto;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Loan;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FineOutputDto {
    private Long fineId;
    private Loan loan;
    private BigDecimal amount;
    private boolean paid;
    private LocalDateTime calculatedAt;
}
