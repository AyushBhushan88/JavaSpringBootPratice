package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping("")
    public List<JournalEntry> getAll(){
        return  journalEntryService.getAll();
    }
    @PostMapping()
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return myEntry;


    }
    @GetMapping("id/{myId}")
    public Optional<JournalEntry> byId(@PathVariable String myId ){
            return journalEntryService.getId(myId);

        }
    @DeleteMapping("id/{myId}")
    public String deletebyId(@PathVariable String myId ){
        journalEntryService.deleteId(myId);
        return "Deleted";
      }

      @PutMapping
      public JournalEntry updateJorunal(@PathVariable String id, @RequestBody JournalEntry newEntry){
          JournalEntry old=journalEntryService.getId(id).orElse(null);
          if(old!=null){
              old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("")? newEntry.getTitle() : old.getTitle() );
              old.setContent(newEntry.getContent()!=null&& !newEntry.getContent().equals("")? newEntry.getContent() : old.getContent());
          }
          journalEntryService.saveEntry(old);
          return old;
      }
    }


