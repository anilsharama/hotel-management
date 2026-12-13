package com.example.user.Cantroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.user.Services.UserService;
import com.example.user.model.entity.user;
import java.util.List;


@RestController 
@RequestMapping ("/users")
public class UserController {
    

   
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<user> createUser(@RequestBody user User){
        user User1 = userService.saveUser(User);
        return new ResponseEntity<>(User1, HttpStatus.CREATED);
    }
    @GetMapping ("/{id}")
    public ResponseEntity<user> getUserById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }
    @GetMapping ("/all")
    public ResponseEntity<List<user>> getAllUsers(){
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }
    
}
