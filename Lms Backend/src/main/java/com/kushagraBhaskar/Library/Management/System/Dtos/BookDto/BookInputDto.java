package com.kushagraBhaskar.Library.Management.System.Dtos.BookDto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@RequiredArgsConstructor
public class BookInputDto {

        public String bookName;
        public String bookAuthor;
        public Integer bookCopies;

}
