package com.falkenberg.family_guy.service;

import com.falkenberg.family_guy.repository.IPeopleRepository;
import com.falkenberg.family_guy.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CharacterService {

    private final IPeopleRepository iPeopleRepository;

    @Autowired
    public CharacterService(IPeopleRepository iPeopleRepository){
        this.iPeopleRepository=iPeopleRepository;
    }

    public void addCharacter(Person personRecord){
        iPeopleRepository.save(personRecord);
    }

}
