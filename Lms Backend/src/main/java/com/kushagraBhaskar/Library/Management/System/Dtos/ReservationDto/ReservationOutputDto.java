package com.kushagraBhaskar.Library.Management.System.Dtos.ReservationDto;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import com.kushagraBhaskar.Library.Management.System.Enums.ReservationStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationOutputDto {
    private Long reservationId;
    private Member member;
    private Book book;
    private LocalDateTime reservedAt;
    private ReservationStatus reservationStatus;
}

