package com.kushagraBhaskar.Library.Management.System.Services;

import com.kushagraBhaskar.Library.Management.System.Dtos.FineDto.FineInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.FineDto.FineOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Fine;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Loan;
import com.kushagraBhaskar.Library.Management.System.Repository.FineRepository;
import com.kushagraBhaskar.Library.Management.System.Repository.LoanRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static java.time.temporal.ChronoUnit.DAYS;

@Service
@AllArgsConstructor
public class FineServices {

    final FineRepository fineRepository;
    final ModelMapper modelMapper;
    final LoanRepository loanRepository;

    public List<FineOutputDto> getAllFines() {
        List<Fine> fines = fineRepository.findAll();
        return fines
                .stream()
                .map(fine->modelMapper.map(fine, FineOutputDto.class))
                .toList();
    }

    public FineOutputDto getFineById(Long id) {
        Fine fine = fineRepository
                .findById(id)
                .orElseThrow(
                        ()->new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Fine not Found!"
                        )
                );
        return modelMapper.map(fine, FineOutputDto.class);
    }

    public FineOutputDto createNewFine(FineInputDto fn) {

        Loan loan = loanRepository
                .findById(fn.getLoanId())
                .orElseThrow(
                        ()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No Loan found!"
                ));

        if(loan.getReturnDate()!=null)
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Loan already Returned"
            );

        if(!LocalDate.now().isAfter(loan.getDueDate()))
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "The Due Date has Not Passed Yet!"
            );

        if(fineRepository.existsByLoanId(fn.getLoanId()))
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "The Fine already exists for the loan!"
            );

        BigDecimal DAILY_FINE = BigDecimal.valueOf(5);
        long overDueDays = DAYS.between(loan.getDueDate(), LocalDateTime.now());
        BigDecimal fineAmt = DAILY_FINE.multiply(BigDecimal.valueOf(overDueDays));


        Fine fine = new Fine();
        fine.setLoan(loan);
        fine.setAmount(fineAmt);
        fine.setCalculatedAt(LocalDateTime.now());
        fineRepository.save(fine);
        return modelMapper.map(fine, FineOutputDto.class);
    }

    public FineOutputDto patchFine(Long id) {
        Fine fine = fineRepository
                .findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No fine with such id!"
                ));

        if(LocalDateTime.now().isAfter(fine.getCalculatedAt())){
            BigDecimal dailyFine = BigDecimal.valueOf(5);
            long overDueDays = DAYS.between(LocalDateTime.now(),fine.getCalculatedAt());
            BigDecimal payableFine = dailyFine.multiply(BigDecimal.valueOf(overDueDays));

            fine.setAmount(payableFine);
            fine.setCalculatedAt(LocalDateTime.now());
        }
        return modelMapper.map(fine, FineOutputDto.class);
    }

    public FineOutputDto payFine(Long id) {
        Fine fine = fineRepository
                .findById(id)
                .orElseThrow(()-> new ResponseStatusException
                        (
                                HttpStatus.NOT_FOUND,
                                "No Fine with the entered id"
                        ));

        if(!LocalDateTime.now().isEqual(fine.getCalculatedAt())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Update fine before paying!"
            );
        }
        fine.setPaid(true);
        return modelMapper.map(fine, FineOutputDto.class);
    }

    public void deleteFineData(Long id) {
        fineRepository.deleteById(id);
    }
}
