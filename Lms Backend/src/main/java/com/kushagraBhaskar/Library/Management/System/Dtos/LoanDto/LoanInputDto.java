package com.kushagraBhaskar.Library.Management.System.Dtos.LoanDto;

import lombok.*;
import jakarta.validation.constraints.NotNull;
@Data
public class LoanInputDto {

    @NotNull
    private Long bookId;

    @NotNull
    private Long memberId;
}
