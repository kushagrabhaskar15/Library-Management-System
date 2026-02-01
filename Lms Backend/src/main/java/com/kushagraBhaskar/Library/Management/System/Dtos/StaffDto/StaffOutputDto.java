package com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StaffOutputDto {
    Long id;
    String firstName;
    String lastName;
    String email;
}
