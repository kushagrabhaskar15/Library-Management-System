package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto.LoanInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto.LoanOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Loan;
import com.kushagraBhaskar.Library.Management.System.Enums.LoanStatus;
import com.kushagraBhaskar.Library.Management.System.Services.LoanServices;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanController {
    final LoanServices loanServices;

    @GetMapping
    public ResponseEntity<List<LoanOutputDto>> getAllLoans(){
        return ResponseEntity.ok(loanServices.getAllLoans());
    }

    @GetMapping("/{loanId}")
    public ResponseEntity<LoanOutputDto> getLoanById(@PathVariable Long loanId){
        return ResponseEntity.ok(loanServices.getLoanById(loanId));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<LoanOutputDto>> getAllLoansOfMember(@PathVariable Long memberId){
        return ResponseEntity.ok(loanServices.getAllLoansOfMember(memberId));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<LoanOutputDto>> getAllLoansByBookId(@PathVariable Long bookId){
        return ResponseEntity.ok(loanServices.getAllLoansByBookId(bookId));
    }

    @GetMapping("/issue-date/{issueDate}")
    public ResponseEntity<List<LoanOutputDto>> getLoansByIssueDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate issueDate
    ){
        return ResponseEntity.ok(loanServices.getLoansByIssueDate(issueDate));
    }

    @GetMapping("/return-date/{returnDate}")
    public ResponseEntity<List<LoanOutputDto>> getLoansByReturnDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDateTime returnDate
    ){
        return ResponseEntity.ok(loanServices.getLoansByReturnDate(returnDate));
    }

    @GetMapping("/due-date/{dueDate}")
    public ResponseEntity<List<LoanOutputDto>> getLoansByDueDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dueDate
    ){
        return ResponseEntity.ok(loanServices.getLoansByDueDate(dueDate));
    }

    @GetMapping("/status/{loanStatus}")
    public ResponseEntity<List<LoanOutputDto>> getLoansByLoanStatus(@PathVariable LoanStatus loanStatus){
        return ResponseEntity.ok(loanServices.getLoansByLoanStatus(loanStatus));
    }

    @PostMapping
    public ResponseEntity<LoanOutputDto> postLoan(@RequestBody LoanInputDto loan){
        return ResponseEntity.status(HttpStatus.CREATED).body(loanServices.postLoan(loan));
    }

    @PatchMapping("/{id}/return-loan")
    public ResponseEntity<LoanOutputDto> returnLoan(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(loanServices.returnLoan(id));
    }

    @PatchMapping("/{id}/extend-loan")
    public ResponseEntity<LoanOutputDto> extendLoan(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(loanServices.extendLoan(id));
    }


}
