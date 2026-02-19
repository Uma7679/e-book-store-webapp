package com.umakant.ebookstore.repository;

import com.umakant.ebookstore.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    Optional<Book> findBookByName(String bookName);
    Book getBooksById(long id);
    Book getBooksByName(String name);

    @Query("SELECT DISTINCT language FROM Book")
    List<String> getAllDistinctLanguages();

    @Query("SELECT DISTINCT booktype FROM Book")
    List<String> getBooktypes();

//    @Query("SELECT b FROM Book b ORDER BY b.booksales DESC LIMIT 6")
//    List<Book> findBookBySales();

    List<Book> findTop6ByOrderByBooksalesDesc();

    @Query("SELECT b FROM Book b WHERE (b.language in :languages) AND (b.booktype in :booktypes)")
    Page<Book> findByLanguageAndBooktype(
            @Param("languages") List<String> languages,
            @Param("booktypes") List<String> booktypes,
            PageRequest pageRequest
    );

    @Query("SELECT b FROM Book b WHERE (b.language in :languages)")
    Page<Book> findByLanguage(
            @Param("languages") List<String> languages,
//            @Param("booktype") List<String> booktypes,
            PageRequest pageRequest
    );

    @Query("SELECT b FROM Book b WHERE (b.booktype in :booktypes)")
    Page<Book> findByBooktype (
//            @Param("languages") List<String> languages,
            @Param("booktypes") List<String> booktypes,
            PageRequest pageRequest
    );

}
