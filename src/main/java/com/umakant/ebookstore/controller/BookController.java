package com.umakant.ebookstore.controller;


import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.service.BookService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpRequest;
import java.util.List;

@Controller
public class BookController {
    private final BookService bookService;
    private final Logger logger;

    public BookController(BookService bookService) {
        this.bookService = bookService;
        this.logger = LoggerFactory.getLogger("BookControllerLogger");
    }


    @RequestMapping("/books")
    public String getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(value = "languages", required = false) List<String> languages,
            @RequestParam(value = "booktypes", required = false) List<String> booktypes,
            Model model) {

        model.addAttribute("selectedLanguages", languages);
        model.addAttribute("selectedBooktypes", booktypes);
        logger.info("page: " + page);
        logger.info("size: " + size);
        logger.info("languages: " + languages);
        logger.info("booktypes: " + booktypes);

        URI uri = UriComponentsBuilder.fromUriString("http://localhost:8081/books")
                .queryParam("languages", String.join("," , languages==null?List.of():languages))
                .queryParam("booktypes", String.join(",", booktypes==null?List.of():booktypes))
                .queryParam("size", size)
                .build()
                .toUri();

        if(languages != null && languages.isEmpty()){
            languages = null;
        }

        if(booktypes != null && booktypes.isEmpty()){
            booktypes = null;
        }

        Page<Book> booksPage = bookService.getBookByFilteration(page, size, languages, booktypes);
        List<String> language = bookService.getLanguages();
        List<String> booktype = bookService.getBooktype();

        model.addAttribute("languages", language);
        model.addAttribute("booktypes", booktype);
        model.addAttribute("booksPage", booksPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", booksPage.getTotalPages());
        model.addAttribute("pageUrl", uri);
        return "books";
    }

    @GetMapping("/book/{name}")
    public String viewBookDetails(@PathVariable String name, Model model){
        Book book = bookService.getBookByName(name);
        model.addAttribute("book", book);
        return "book";
    }


}
