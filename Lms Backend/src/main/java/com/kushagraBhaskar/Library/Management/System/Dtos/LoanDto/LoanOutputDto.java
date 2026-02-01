package com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import com.kushagraBhaskar.Library.Management.System.Enums.LoanStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class LoanOutputDto {

    private Long loanId;
    private Book book;
    private Member member;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDateTime returnedAt;
    private int extensionCount;
    private LoanStatus loanStatus;
}
