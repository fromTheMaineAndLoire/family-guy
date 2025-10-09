package com.falkenberg.family_guy.controller;

import com.falkenberg.family_guy.service.CharacterService;
import com.falkenberg.family_guy.entity.Person;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/v1/character")
public class CharacterController {

    private final List<Person> personRecordList;

    private final CharacterService characterService;

    public CharacterController(List<Person> personRecordList, CharacterService characterService){
        this.personRecordList=personRecordList;
        this.characterService=characterService;
    }


    @PostMapping(path = "/",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> addCharacter(@RequestBody Person person){
        characterService.addCharacter(person);
        return ResponseEntity.created(URI.create("/")).build();
    }

    @GetMapping(path = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Person> getCharacters(){
        return personRecordList;
    }

    @PutMapping(path = "/{id}",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> replaceCharacters(int id, @PathVariable Person personRecord){
        Person personRecord1=personRecordList.get(id);


        personRecordList.remove(personRecord1);
        personRecordList.add(personRecord);

        return ResponseEntity.ok().build();
    }

    @PatchMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> updateCharacters(Long id, @PathVariable Person personRecord){
        return ResponseEntity.ok().build();
    }

}
