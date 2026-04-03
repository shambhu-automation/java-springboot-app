package net.engineeringdigest.journalApp.controler;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.UserEntity;
import net.engineeringdigest.journalApp.services.JournalAppServices;
import net.engineeringdigest.journalApp.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalAppControler {
    @Autowired
    private JournalAppServices journalAppServices;
    @Autowired
    private UserService userService;

//    @GetMapping
//    public ResponseEntity<?> getAllJournals(){
//        List<JournalEntity> all= journalAppServices.findAllJournal();
//        if (all !=null && !all.isEmpty())
//          return new ResponseEntity<>(all, HttpStatus.OK);
//        else
//            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//
//    }

    @GetMapping
    public ResponseEntity<?> getAllJournalsByUser(){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        UserEntity user = userService.findByUserName(username);
        List<JournalEntity> all= user.getJournalEntries();
        if (all !=null && !all.isEmpty())
            return new ResponseEntity<>(all, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @PostMapping
    public ResponseEntity<JournalEntity> addJournals(@RequestBody JournalEntity journal){
        try{
            Authentication auth= SecurityContextHolder.getContext().getAuthentication();
            String username=auth.getName();
            return new ResponseEntity<JournalEntity>(journalAppServices.addJournal(journal,username),HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<JournalEntity>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{jId}")
    public ResponseEntity<JournalEntity> getJournalById(@PathVariable ObjectId jId){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        UserEntity user = userService.findByUserName(username);
       List<JournalEntity>  list = user.getJournalEntries().stream().filter(x->x.getId().equals(jId)).collect(Collectors.toList());

       if(!list.isEmpty()){
           Optional<JournalEntity> journalEntity = journalAppServices.findJournalById(jId);
           if (journalEntity.isPresent())
               return new ResponseEntity<JournalEntity>(journalEntity.get(), HttpStatus.OK);
       }
      return new ResponseEntity<JournalEntity>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{jId}")
    public ResponseEntity<?> deleteJournalById(@PathVariable ObjectId jId){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        UserEntity user = userService.findByUserName(username);
        List<JournalEntity>  list = user.getJournalEntries().stream().filter(x->x.getId().equals(jId)).collect(Collectors.toList());
        if(!list.isEmpty()){
        return new ResponseEntity<>(journalAppServices.deleteJournalById(jId,username),HttpStatus.NO_CONTENT);
        }
        else return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/id/{jId}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId jId,@RequestBody JournalEntity journal){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        UserEntity user = userService.findByUserName(username);
        List<JournalEntity>  list = user.getJournalEntries().stream().filter(x->x.getId().equals(jId)).collect(Collectors.toList());
        if(!list.isEmpty()){
        if (journal!=null)
         return new ResponseEntity<>(journalAppServices.updateJournal(jId,journal),HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
