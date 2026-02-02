package com.kushagraBhaskar.Library.Management.System.Entitiy;

import com.kushagraBhaskar.Library.Management.System.Enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberId;

    @Column(nullable = false)
    private String memberName;

    @Column(nullable = false)
    @Min(18)
    private Integer memberAge;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Gender memberGender;

    @OneToMany
    @JoinColumn(name = "loan_id")
    private List<Loan> loan;

}
