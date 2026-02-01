package com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class StaffInputDto {
    String StaffFirstName;
    String StaffLastName;
    String StaffEmail;
}
