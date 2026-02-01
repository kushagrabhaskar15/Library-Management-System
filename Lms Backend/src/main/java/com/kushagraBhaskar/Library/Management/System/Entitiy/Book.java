package com.kushagraBhaskar.Library.Management.System.Entitiy;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    public Long bookId;

    @Column(nullable = false)
    public String bookName;

    @Column(nullable = false)
    public String bookAuthor;

    @Column(nullable = false)
    @Min(0)
    public Integer bookCopies;

}
