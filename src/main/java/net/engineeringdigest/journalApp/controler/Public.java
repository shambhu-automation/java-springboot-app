package net.engineeringdigest.journalApp.controler;

import net.engineeringdigest.journalApp.entity.UserEntity;
import net.engineeringdigest.journalApp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("public")
public class Public {
    @Autowired
    private UserService userService;

    @GetMapping("healthy")
    public String health(){
        return "Healthy";
    }

    @PostMapping("/create-user")
    public UserEntity createUser(@RequestBody UserEntity user){
        return userService.addUser(user);
    }

}