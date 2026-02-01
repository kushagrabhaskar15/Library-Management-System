package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.BookDto.BookInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.BookDto.BookOutputDto;
import com.kushagraBhaskar.Library.Management.System.Services.BookServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    final BookServices bookServices;

    @GetMapping("/{id}")
    ResponseEntity<BookOutputDto> getBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookServices.getBookById(id));
    }

    @GetMapping
    ResponseEntity<List<BookOutputDto>> getBooksByName(
        @RequestParam(required = false) String bookName,
        @RequestParam(required = false) String author
        ){
        if(bookName==null && author!=null){
            return ResponseEntity.ok(bookServices.getBooksByAuthor(author));
        }else if(author==null && bookName!=null) {
            return ResponseEntity.status(HttpStatus.OK).body(bookServices.getBooksByName(bookName));
        }
        else if(author!=null && bookName!=null){
            return ResponseEntity.ok(bookServices.getBookByNameAndAuthor(bookName,author));
        }
        return ResponseEntity.ok(bookServices.getAllBooks());
    }

    @PostMapping
    ResponseEntity<BookOutputDto> addBook(@RequestBody BookInputDto book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookServices.addBook(book));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookServices.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    ResponseEntity<BookOutputDto> putBook(@PathVariable Long id,
                                          @RequestBody BookInputDto book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookServices.putBook(id,book));
    }

    @PatchMapping("/{id}")
    ResponseEntity<BookOutputDto> patchBook(@PathVariable Long id,
                                            @RequestBody BookInputDto book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookServices.patchBook(id,book));
    }

}
