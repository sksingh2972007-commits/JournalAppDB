package net.engineering.JornalApp.controller;

import net.engineering.JornalApp.Repository.userRepository;
import net.engineering.JornalApp.entity.User;
import net.engineering.JornalApp.entity.journalEntry;
import net.engineering.JornalApp.service.journalEntryService;
import net.engineering.JornalApp.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private userService userService;

    @Autowired
    private userRepository userRepository;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAll();
    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
        User userFromDb=userService.findByUserName(userName);
        if(userFromDb == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        if(user.getPassword() != null && !user.getPassword().isEmpty()){
            userFromDb.setPassword(user.getPassword());
            userService.saveNewUser(userFromDb); // This will encode password
        } else if(user.getUsername() != null && !user.getUsername().isEmpty()){
            userFromDb.setUserName(user.getUsername());
            userService.saveUser(userFromDb); // Don't re-encode
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<?>deleteUserById(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
