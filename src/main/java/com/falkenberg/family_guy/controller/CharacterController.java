package com.falkenberg.family_guy.controller;

import com.falkenberg.family_guy.CharacterDto;
import com.falkenberg.family_guy.service.CharacterService;
import com.falkenberg.family_guy.entity.Person;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/v1/character")
public class CharacterController {


    private final CharacterService characterService;

    public CharacterController(CharacterService characterService){
        this.characterService=characterService;
    }

    @PostMapping(path = "/",consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAuthority('SCOPE_falkenberg_write')")
    public ResponseEntity<Void> addCharacter(@RequestBody CharacterDto person){
        characterService.addCharacter(person);
        return ResponseEntity.created(URI.create("/")).build();
    }

    @GetMapping(path = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAuthority('SCOPE_falkenberg_read')")
    public ResponseEntity<String> getCharacters(){
        return ResponseEntity.ok(characterService.getAllCharacters().toString());
    }

    /**@PutMapping(path = "/{id}",consumes = MediaType.APPLICATION_JSON_VALUE)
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
    **/

}
