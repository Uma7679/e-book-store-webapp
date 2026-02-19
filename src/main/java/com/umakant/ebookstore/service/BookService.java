package com.umakant.ebookstore.service;

import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book b){
        Optional<Book> book = bookRepository.findBookByName(b.getName());
        Book result;
        if(book.isEmpty()){
            result = bookRepository.save(b);
            return result;
        }
        Logger logger = LoggerFactory.getLogger("insertLogger");
        logger.info("Unable to Insert Book");
        Book emptyBook = new Book();
        return emptyBook;
    }

    public List<Book> getBookBySales(){
        return bookRepository.findTop6ByOrderByBooksalesDesc();
    }

    public Book getBook(long id){
        return bookRepository.getBooksById(id);
    }

    public Book getBookByName(String name){
        return bookRepository.getBooksByName(name);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public List<String> getLanguages(){
        return bookRepository.getAllDistinctLanguages();
    }

    public List<String> getBooktype(){
        return bookRepository.getBooktypes();
    }

    public Page<Book> getAllBookbyPagination(int page, int pageNumber){
        Page<Book> books = bookRepository.findAll(PageRequest.of(page, pageNumber));
        return books;
    }

    public Page<Book> getBookByFilteration(int page, int size, List<String> languages, List<String> booktypes){
        PageRequest pageRequest = PageRequest.of(page, size);
        if(languages != null && booktypes!=null){
            return bookRepository.findByLanguageAndBooktype(languages, booktypes, pageRequest);
        }
        else if (languages != null){
            return bookRepository.findByLanguage(languages, pageRequest);
        }
        else if (booktypes != null){
            return bookRepository.findByBooktype(booktypes, pageRequest);
        }
        return bookRepository.findAll(PageRequest.of(page, size));
    }


    public String updateBook(Book updatedBook){
        Boolean isBookAvailable = bookRepository.existsById(updatedBook.getId());
        if(isBookAvailable){
            bookRepository.save(updatedBook);
            return "Book Saved";
        }
        else {
            return "Book is not updated";
        }
    }

    public void deleteBook(Long bid){
        bookRepository.deleteById(bid);
    }

}
