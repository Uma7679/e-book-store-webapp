package com.umakant.ebookstore.controller;


import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class HomeController {
    private final BookService bookService;
    HomeController(BookService bookService){
        this.bookService = bookService;
    }

    Logger logger = LoggerFactory.getLogger("HomeControllerLogger");

    @GetMapping("/")
    public String home(Model model){
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        String username = auth.getName();
//        auth.getPrincipal();
//        auth.isAuthenticated();


//        logger.info("username " + username);

        List<Book> getBookBySales = bookService.getBookBySales();
        model.addAttribute("bookBySales", getBookBySales);
//        model.addAttribute("authenticationObject", auth);
        return "home";
    }

    @GetMapping("/about")
    public String about(){
        return "about";
    }

    @GetMapping("/event")
    public String event(){
        return "event";
    }

    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }



}
