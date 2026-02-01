package com.kushagraBhaskar.Library.Management.System.Dtos.BookDto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Data
@Getter
@Setter
@RequiredArgsConstructor
public class BookOutputDto {

    public Long bookId;
    public String bookName;
    public String bookAuthor;
    public Integer bookCopies;

}