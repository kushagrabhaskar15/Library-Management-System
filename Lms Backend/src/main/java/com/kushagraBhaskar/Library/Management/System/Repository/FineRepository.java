package com.kushagraBhaskar.Library.Management.System.Repository;


import com.kushagraBhaskar.Library.Management.System.Entitiy.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FineRepository extends JpaRepository<Fine,Long> {

    boolean existsByLoanId(Long loanId);
}
