package com.umakant.ebookstore.service;

import com.umakant.ebookstore.config.UserAuthority;
import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.model.User;
import com.umakant.ebookstore.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User addUser(User u){
        Optional<User> user = userRepository.findUserByEmail(u.getUsername());
        User result;
        if(user.isEmpty()){
            result = userRepository.save(u);
            return result;
        }
        User emptyUser = new User();
        return emptyUser;
    }

    public Boolean getUser(User u){
        return userRepository.existsByEmail(u.getEmail());
    }

    public void createUser(String username,String email, String password) {
        User appUser = new User();
        appUser.setUsername(username);
        appUser.setEmail(email);
        appUser.setPassword(passwordEncoder.encode(password));
        UserAuthority userAuthority = new UserAuthority();
        userAuthority.setAuthority("ROLE_USER");
        appUser.setUserAuthority(userAuthority);
        userRepository.save(appUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username);
    }
}
