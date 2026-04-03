package net.engineeringdigest.journalApp.controler;

import net.engineeringdigest.journalApp.entity.UserEntity;
import net.engineeringdigest.journalApp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserControler {
    @Autowired
    private UserService userService;

    @PutMapping
   public ResponseEntity<?> updateUser(@RequestBody UserEntity user){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
       UserEntity userInDB=userService.findByUserName(username);
       if(userInDB!=null){
           userInDB.setUserName(user.getUserName());
           userInDB.setPassword(user.getPassword());
           userService.addUser(userInDB);
       }
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }
}
