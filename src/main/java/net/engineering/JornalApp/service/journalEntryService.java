package net.engineering.JornalApp.service;


import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import net.engineering.JornalApp.Repository.journalEntryRepository;
import net.engineering.JornalApp.entity.User;
import net.engineering.JornalApp.entity.journalEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Slf4j
@Service
public class journalEntryService {

    @Autowired
    private journalEntryRepository journalEntryRepository;

    @Autowired
    private userService userService;


    @Transactional
    public void saveEntry(journalEntry journalEntry,String userName) {
        try {
            User user = userService.findByUserName(userName); // Find user
            journalEntry.setDate(LocalDateTime.now());
            journalEntry savedEntry = journalEntryRepository.save(journalEntry);   // Save journal entry to database first
            user.getJournalEntries().add(savedEntry);    // Add to user's journal entries list
            userService.saveUser(user); // Save the updated user to database

        } catch (Exception e) {
            throw new RuntimeException("an error occured while saving the entry" ,e);
        }
    }

    public void saveEntry(journalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<journalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<journalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public  boolean deleteById(ObjectId id, String userName){
        boolean removed=false;
        try {
            User user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if (removed) {
                userService.saveUser(user);
                journalEntryRepository.deleteById(id);
            }
        }catch (Exception e){
            System.out.println(e);
            throw new RuntimeException("An error occured while saving the entry." ,e);
        }
        return removed;
    }
}
