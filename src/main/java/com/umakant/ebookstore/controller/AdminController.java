package com.umakant.ebookstore.controller;


import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.model.User;
import com.umakant.ebookstore.service.BookService;
import com.umakant.ebookstore.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final BookService bookService;
    private final UserService userService;

    AdminController(BookService bookService, UserService userService){
        this.bookService = bookService;
        this.userService = userService;
    }

    @GetMapping("/add-book")
    public String addBook(){
        return "admin_components/add-book";
    }

    @PostMapping("/add-book")
    public String addBookPostHandle(@ModelAttribute Book book, Model model){
        Book savedBook = bookService.addBook(book);
        model.addAttribute("book", savedBook);
        return "admin_components/add-book-success";
    }

    @GetMapping("/login")
    public String login(){
        return "admin_components/login";
    }

//    @PostMapping("/login")
//    public String login(@ModelAttribute User user, Model model){
//        Boolean userExists = userService.getUser(user);
//        if(userExists){
//            return "admin_components/login-success";
//        }
//        else {
//            return "admin_components/login";
//        }
//    }

    @GetMapping("/sign-up")
    public String signUp(){
        return "admin_components/sign-up";
    }

    @PostMapping("/sign-up")
    public String signUp(@ModelAttribute User user, Model model){
//        User user1 = userService.addUser(user);
        userService.createUser(user.getUsername(), user.getEmail(), user.getPassword());
//        model.addAttribute("user", user1);
        return "redirect:/";
    }
}

