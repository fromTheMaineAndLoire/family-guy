package com.falkenberg.family_guy;

import com.falkenberg.family_guy.entity.Person;
import com.falkenberg.family_guy.repository.IPeopleRepository;
import com.falkenberg.family_guy.service.CharacterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CharacterServiceTest {


    @InjectMocks
    CharacterService characterService;

    @Mock
    IPeopleRepository iPeopleRepository;



    @BeforeEach
    void setUp(){
    }

    @Test
    void return_True_When_Insert_a_Character(){


        iPeopleRepository = mock(IPeopleRepository.class);
        characterService = new CharacterService(iPeopleRepository);

        CharacterDto characterDto = new CharacterDto();
        characterDto.setFamilyName("Grifin");
        characterDto.setLastName("Peter");
        characterDto.setStatus("Father");

        characterService.addCharacter(characterDto);

        assertThat(characterService.getAllCharacters().size()).isEqualTo(1);


    }


}
