package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.UserEntity;
import net.engineeringdigest.journalApp.repository.JournalRepository.JournalRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Component
public class JournalAppServices {

    @Autowired
    private JournalRepository journalRepository;

    @Autowired
    private UserService userService;

    public List<JournalEntity> findAllJournal(){
        return journalRepository.findAll();
    }
//    @Transactional
    public JournalEntity addJournal(JournalEntity e, String userName){
        UserEntity user = userService.findByUserName(userName);
        e.setJournalDate(LocalDate.now());
        JournalEntity saved= journalRepository.save(e);
        user.getJournalEntries().add(saved);
        userService.saveUser(user);
        return saved;
    }

    public Optional<JournalEntity> findJournalById(ObjectId id){
        return journalRepository.findById(id);
    }

    public String deleteJournalById(ObjectId id,String userName){
        UserEntity user = userService.findByUserName(userName);
        user.getJournalEntries().removeIf(x->x.getId().equals(id));
        userService.saveUser(user);
         journalRepository.deleteById(id);
         return id+ " is deleted successfully.";
    }

    public JournalEntity updateJournal(ObjectId id, JournalEntity e){
    JournalEntity old= journalRepository.findById(id).orElse(null);
    if (old!=null){
        old.setTitle(e.getTitle()!=null && e.getTitle()!=""?e.getTitle(): old.getTitle());
        old.setContent(e.getContent()!=null && e.getContent()!=""?e.getContent(): old.getContent());
    }
    journalRepository.save(old);
    return old;
    }
}
