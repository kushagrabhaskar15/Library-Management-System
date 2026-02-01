package com.kushagraBhaskar.Library.Management.System.Services;

import com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto.LoanInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto.LoanOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Loan;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import com.kushagraBhaskar.Library.Management.System.Enums.LoanStatus;
import com.kushagraBhaskar.Library.Management.System.Repository.BookRepository;
import com.kushagraBhaskar.Library.Management.System.Repository.LoanRepository;
import com.kushagraBhaskar.Library.Management.System.Repository.MemberRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class LoanServices {
    final LoanRepository loanRepository;
    final BookRepository bookRepository;
    final MemberRepository memberRepository;
    final ModelMapper modelMapper;

    public List<LoanOutputDto> getAllLoans() {
        List<Loan> loans = loanRepository.findAll();
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public List<LoanOutputDto> getAllLoansOfMember(Long memberId) {
        List<Loan> loans = loanRepository.findAllByMember_Id(memberId);
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public LoanOutputDto getLoanById(Long loanId) {
        Loan loan = loanRepository
                .findById(loanId)
                .orElseThrow(()->new RuntimeException("No Loan with such Id!"));
        return modelMapper.map(loan, LoanOutputDto.class);
    }

    public List<LoanOutputDto> getAllLoansByBookId(Long bookId) {
        List<Loan> loans = loanRepository.findAllByBook_Id(bookId);
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public List<LoanOutputDto> getLoansByIssueDate(LocalDate issueDate) {
        List<Loan> loans = loanRepository.findAllByIssueDate(issueDate);
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public List<LoanOutputDto> getLoansByReturnDate(LocalDateTime returnDate) {
        List<Loan> loans = loanRepository.findAllByReturnDate(returnDate);
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }
    
    public List<LoanOutputDto> getLoansByDueDate(LocalDate dueDate) {
        List<Loan> loans = loanRepository.findAllByDueDate(dueDate);
        return loans
                .stream()
                .map(loan->modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public List<LoanOutputDto> getLoansByLoanStatus(LoanStatus loanStatus) {
        List<Loan> loans = loanRepository.findAllByLoanStatus(loanStatus);
        return loans
                .stream()
                .map(loan -> modelMapper.map(loan, LoanOutputDto.class))
                .toList();
    }

    public LoanOutputDto postLoan(LoanInputDto loan) {
        Book book = bookRepository
                .findById(loan.getBookId())
                .orElseThrow(()->new RuntimeException("No Book with such id!"));

        Member member = memberRepository
                .findById(loan.getMemberId())
                .orElseThrow(()->new RuntimeException("No member with such id!"));

        Loan newLoan = new Loan();
        newLoan.setBook(book);
        newLoan.setMember(member);
        newLoan.setExtensionCount(0);
        newLoan.setIssueDate(LocalDate.now());
        newLoan.setDueDate(LocalDate.now().plusDays(14));
        newLoan.setLoanStatus(LoanStatus.ISSUED);
        Loan saved = loanRepository.save(newLoan);
        return modelMapper.map(saved, LoanOutputDto.class);
    }

    public LoanOutputDto returnLoan(Long id) {
        Loan loan = loanRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("No Loan with such id!"));
        loan.setReturnDate(LocalDateTime.now());
        Loan save = loanRepository.save(loan);
        return modelMapper.map(save, LoanOutputDto.class);
    }

    public LoanOutputDto extendLoan(Long id){
        Loan loan = loanRepository
                .findById(id)
                .orElseThrow(()->new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Loan not found"
                        )
                );

        if (loan.getReturnDate() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Loan already returned"
            );
        }

        if (loan.getExtensionCount() >= 2) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Maximum extensions reached"
            );
        }

        loan.setDueDate(loan.getDueDate().plusDays(7));
        loan.setExtensionCount(loan.getExtensionCount()+1);
        Loan save = loanRepository.save(loan);
        return modelMapper.map(save, LoanOutputDto.class);
    }
}
