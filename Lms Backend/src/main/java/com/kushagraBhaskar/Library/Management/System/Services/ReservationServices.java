package com.kushagraBhaskar.Library.Management.System.Services;

import com.kushagraBhaskar.Library.Management.System.Dtos.ReservationDto.ReservationInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.ReservationDto.ReservationOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Reservation;
import com.kushagraBhaskar.Library.Management.System.Enums.ReservationStatus;
import com.kushagraBhaskar.Library.Management.System.Repository.BookRepository;
import com.kushagraBhaskar.Library.Management.System.Repository.MemberRepository;
import com.kushagraBhaskar.Library.Management.System.Repository.ReservationRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;


@Service
@AllArgsConstructor
public class ReservationServices {

    final ReservationRepository reservationRepository;
    final BookRepository bookRepository;
    final MemberRepository memberRepository;
    final ModelMapper modelMapper;

    public List<ReservationOutputDto> getAllReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        return reservations
                .stream()
                .map(Reservation->modelMapper.map(Reservation, ReservationOutputDto.class))
                .toList();
    }

    public ReservationOutputDto getReservationById(Long id) {
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(
                        ()->new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Reservation not Found!"
                        )
                );
        return modelMapper.map(reservation, ReservationOutputDto.class);
    }

    public ReservationOutputDto createNewReservation(ReservationInputDto res) {

        Reservation reservation = new Reservation();

        Book book = bookRepository
                .findById(res.getBookId())
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "No Book with such id!"
                ));

        Member member = memberRepository
                .findById(res.getMemberId())
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "No Member with such id!"
                ));

        if(!reservationRepository
                .findByMemberIdAndBookNameAndReservationStatus(
                        book.getBookName(),
                        member.getMemberName(),
                        ReservationStatus.ACTIVE
                ).isEmpty()
        ){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Active Reservation already exists!");
        }

        reservation.setBook(book);
        reservation.setMember(member);
        reservation.setReservedAt(LocalDateTime.now());
        reservation.setReservationStatus(ReservationStatus.ACTIVE);
        Reservation saved = reservationRepository.save(reservation);

        return modelMapper.map(saved, ReservationOutputDto.class);
    }

    public ReservationOutputDto reservationFulfilled(Long id) {
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No Reservation with such id!"
                ));

        if (reservation.getReservationStatus() != ReservationStatus.ACTIVE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "The Reservation Cannot be edited!"
            );
        }
        reservation.setReservationStatus(ReservationStatus.FULFILLED);
        return modelMapper.map(reservation, ReservationOutputDto.class);
    }

    public void deleteReservationData(Long id) {
        reservationRepository.deleteById(id);
    }

    public List<ReservationOutputDto> getReservationByMemberName(String memberName) {
        List<Reservation> reservations = reservationRepository.findAllByMemberName(memberName);
        return reservations
                .stream()
                .map(reservation -> modelMapper.map(reservation, ReservationOutputDto.class))
                .toList();
    }

    public List<ReservationOutputDto> getReservationByBookName(String bookName) {
        List<Reservation> reservations = reservationRepository.findAllByBookName(bookName);
        return reservations
                .stream()
                .map(reservation -> modelMapper.map(reservation, ReservationOutputDto.class))
                .toList();
    }

    public List<ReservationOutputDto> getReservationByBookNameAndMemberName(String bookName, String memberName) {
        List<Reservation> reservations = reservationRepository.findAllByBookNameContainingIgnoreCaseMemberNameContainingIgnoreCase(bookName,memberName);
        return reservations
                .stream()
                .map(reservation -> modelMapper.map(reservation, ReservationOutputDto.class))
                .toList();
    }

    public List<ReservationOutputDto> getReservationByBookId(Long id) {
        List<Reservation> reservations = reservationRepository.findAllByBookId(id);
        return reservations
                .stream()
                .map(reservation -> modelMapper.map(reservation, ReservationOutputDto.class))
                .toList();
    }

    public List<ReservationOutputDto> getReservationByMemberId(Long id) {
        List<Reservation> reservations = reservationRepository.findAllByMemberId(id);
        return reservations
                .stream()
                .map(reservation -> modelMapper.map(reservation, ReservationOutputDto.class))
                .toList();
    }


}
