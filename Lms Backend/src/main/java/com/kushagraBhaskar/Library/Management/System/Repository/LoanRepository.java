package com.kushagraBhaskar.Library.Management.System.Repository;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Loan;
import com.kushagraBhaskar.Library.Management.System.Enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan,Long> {

    List<Loan> findAllByMember_Id(Long memberId);
    List<Loan> findAllByBook_Id(Long bookId);
    List<Loan> findAllByIssueDate(LocalDate issueDate);
    List<Loan> findAllByReturnDate(LocalDateTime returnDate);
    List<Loan> findAllByDueDate(LocalDate dueDate);
    List<Loan> findAllByLoanStatus(LoanStatus loanStatus);
}
