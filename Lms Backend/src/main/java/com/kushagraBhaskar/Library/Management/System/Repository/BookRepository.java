package com.kushagraBhaskar.Library.Management.System.Repository;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {


    public List<Book> findByBookNameContainingIgnoreCase(String bookName);
    public List<Book> findByBookAuthorContainingIgnoreCase(String author);
    public List<Book> findByBookNameContainingIgnoreCaseAndBookAuthorContainingIgnoreCase(String bookName, String author);

}
