package com.falkenberg.family_guy.service;

import com.falkenberg.family_guy.CharacterDto;
import com.falkenberg.family_guy.repository.IPeopleRepository;
import com.falkenberg.family_guy.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CharacterService {

    private final IPeopleRepository iPeopleRepository;

    @Autowired
    public CharacterService(IPeopleRepository iPeopleRepository){
        this.iPeopleRepository=iPeopleRepository;
    }

    public void addCharacter(CharacterDto characterDto){
        Person person = new Person();
        person.setFamilyName(characterDto.getFamilyName());
        person.setLastName(characterDto.getLastName());
        person.setStatus(characterDto.getStatus());
        iPeopleRepository.save(person);
    }

    public List<CharacterDto> getAllCharacters() {

        List<Person> characterArray = iPeopleRepository.findAll();

        List<CharacterDto> characterDtoList = new ArrayList<>();

        if(!characterArray.isEmpty()){

            characterArray.forEach( (characters) -> {
                CharacterDto characterDto = new CharacterDto();
                characterDto.setFamilyName(characters.getFamilyName());
                characterDto.setLastName(characters.getLastName());
                characterDto.setStatus(characters.getStatus());

                characterDtoList.add(characterDto);

            });
        }

        return characterDtoList;
    }


    public Person getSpecificCharacter(Long id){

        Optional<Person> person = iPeopleRepository.findById(id);

        return person.orElse(null);
    }

}
