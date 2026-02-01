package com.kushagraBhaskar.Library.Management.System.Dtos.MembersDto;

import com.kushagraBhaskar.Library.Management.System.Enums.Gender;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MembersOutputDto {

    public Long memberId;
    public String memberName;
    public Integer memberAge;
    public Gender memberGender;
}
