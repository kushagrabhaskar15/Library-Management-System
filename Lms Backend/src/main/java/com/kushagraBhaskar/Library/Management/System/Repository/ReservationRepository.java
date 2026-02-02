package com.kushagraBhaskar.Library.Management.System.Repository;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Reservation;
import com.kushagraBhaskar.Library.Management.System.Enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findAllByBookId(Long bookId);
    List<Reservation> findAllByMemberId(Long memberId);
    List<Reservation> findAllByMemberName(String memberName);
    List<Reservation> findAllByBookName(String bookName);
    List<Reservation> findAllByBookNameContainingIgnoreCaseMemberNameContainingIgnoreCase(String bookName, String MemberName);
    List<Reservation> findByMemberIdAndBookNameAndReservationStatus(String bookName, String memberName, ReservationStatus reservationStatus);
}
