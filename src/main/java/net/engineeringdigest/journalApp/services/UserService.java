package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.UserEntity;
import net.engineeringdigest.journalApp.repository.JournalRepository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public List<UserEntity> findAllUsers(){
        return userRepository.findAll();
    }

    public UserEntity addUser(UserEntity e){
        e.setPassword(passwordEncoder.encode(e.getPassword()));
        e.setRoles(Arrays.asList("USER"));
        return userRepository.save(e);
    }

    public UserEntity saveUser(UserEntity e){
        return userRepository.save(e);
    }

    public Optional<UserEntity> findUserById(ObjectId id){
        return userRepository.findById(id);
    }

    public String deleteUserById(ObjectId id){
        userRepository.deleteById(id);
        return id+ " is deleted successfully.";
    }

    public UserEntity findByUserName(String username){
        return userRepository.findByUserName(username);
    }

}
