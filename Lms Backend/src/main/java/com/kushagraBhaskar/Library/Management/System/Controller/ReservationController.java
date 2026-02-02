package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.ReservationDto.ReservationInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.ReservationDto.ReservationOutputDto;
import com.kushagraBhaskar.Library.Management.System.Services.ReservationServices;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
@AllArgsConstructor
public class ReservationController {
    final ReservationServices reservationServices;

    @GetMapping
    public ResponseEntity<List<ReservationOutputDto>> getReservationByBookId(
            @RequestParam(required = false) String bookName,
            @RequestParam(required = false) String memberName
    ){
        if(bookName==null && memberName!=null){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(reservationServices.getReservationByMemberName(memberName));
        }
        else if (memberName==null && bookName!=null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(reservationServices.getReservationByBookName(bookName));
        }
        else if (memberName!=null && bookName!=null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(reservationServices.getReservationByBookNameAndMemberName(bookName,memberName));

        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reservationServices.getAllReservations());
    }

    @GetMapping("id/{id}")
    public ResponseEntity<ReservationOutputDto> getReservationById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reservationServices.getReservationById(id));
    }

    @GetMapping("book-id/{id}")
    public ResponseEntity<List<ReservationOutputDto>> getReservationByBookId(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reservationServices.getReservationByBookId(id));
    }

    @GetMapping("member-id/{id}")
    public ResponseEntity<List<ReservationOutputDto>> getReservationByMemberId(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reservationServices.getReservationByMemberId(id));
    }

    @PostMapping
    public ResponseEntity<ReservationOutputDto> createNewReservation(@RequestBody ReservationInputDto res){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reservationServices.createNewReservation(res));
    }

    @PatchMapping("/update-Reservation/{id}")
    public ResponseEntity<ReservationOutputDto> patchReservation(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(reservationServices.reservationFulfilled(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservationData(@PathVariable Long id){
        reservationServices.deleteReservationData(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
