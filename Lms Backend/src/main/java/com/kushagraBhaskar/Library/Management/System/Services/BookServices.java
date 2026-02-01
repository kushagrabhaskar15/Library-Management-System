package com.kushagraBhaskar.Library.Management.System.Services;

import com.kushagraBhaskar.Library.Management.System.Dtos.BookDto.BookInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.BookDto.BookOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import com.kushagraBhaskar.Library.Management.System.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class BookServices{
    public final BookRepository bookRepository;
    public final ModelMapper modelMapper;

    public List<BookOutputDto> getAllBooks() {
        List<Book> books =  bookRepository.findAll();
        return books
                .stream()
                .map(book-> modelMapper.map(book,BookOutputDto.class))
                .toList();
    }

    public BookOutputDto getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(()->new RuntimeException("Id Not Found!"));
        return modelMapper.map(book, BookOutputDto.class);
    }

    public List<BookOutputDto> getBooksByAuthor(String author) {
        List<Book> books = bookRepository.findByBookAuthorContainingIgnoreCase(author);
        return books
                .stream()
                .map(book->modelMapper.map(book,BookOutputDto.class))
                .toList();
    }

    public List<BookOutputDto> getBooksByName(String bookName) {
        List<Book> books = bookRepository.findByBookNameContainingIgnoreCase(bookName);
        return books
                .stream()
                .map(book->modelMapper.map(book,BookOutputDto.class))
                .toList();
    }

    public List<BookOutputDto> getBookByNameAndAuthor(String bookName, String author) {
        List<Book> books = bookRepository.findByBookNameContainingIgnoreCaseAndBookAuthorContainingIgnoreCase(bookName,author);
        return books
                .stream()
                .map(book->modelMapper.map(book,BookOutputDto.class))
                .toList();
    }

    public BookOutputDto addBook(BookInputDto book) {
        Book book1 = modelMapper.map(book, Book.class);
        Book newbook = bookRepository.save(book1);
        return modelMapper.map(newbook, BookOutputDto.class);
    }

    public void deleteBook(Long id) {
        Book book = bookRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("No Book with such id!"));
        bookRepository.delete(book);
    }

    public BookOutputDto putBook(Long id, BookInputDto book) {
        Book oldBook = bookRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("No Book with such id!"));
        oldBook.setBookName(book.getBookName());
        oldBook.setBookAuthor(book.getBookAuthor());
        oldBook.setBookCopies(book.getBookCopies());
        Book newBook = bookRepository.save(oldBook);
        return modelMapper.map(newBook, BookOutputDto.class);
    }

    public BookOutputDto patchBook(Long id, BookInputDto book) {
        Book oldBook = bookRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("No Book with such id!"));
        if(book.getBookName()!=null) {
            oldBook.setBookName(book.getBookName());
        }
        if(book.getBookAuthor()!=null) {
            oldBook.setBookAuthor(book.getBookAuthor());
        }
        if(book.getBookCopies()!=null) {
            oldBook.setBookCopies(book.getBookCopies());
        }
        Book newBook = bookRepository.save(oldBook);
        return modelMapper.map(newBook, BookOutputDto.class);
    }
}
