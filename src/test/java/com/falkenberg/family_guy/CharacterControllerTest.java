package com.falkenberg.family_guy;

import com.falkenberg.family_guy.controller.CharacterController;
import com.falkenberg.family_guy.entity.Person;
import com.falkenberg.family_guy.service.CharacterService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class CharacterControllerTest {

    @Mock
    CharacterService characterService;

    @InjectMocks
    CharacterController characterController;

    @Test
    void addCharacter_ReturnCreatedResponse_WhenRequestIsValid(){

        CharacterDto characterDto = new CharacterDto();
        ResponseEntity<Void> response = characterController.addCharacter(characterDto);
        assertEquals(HttpStatus.CREATED,response.getStatusCode());

    }

    @Test
    void getCharacter_ReturnListResponse_WhenRequestIsValid(){

        ResponseEntity<String> responseEntityTest = characterController.getCharacters();
        assertEquals(HttpStatus.OK,responseEntityTest.getStatusCode());

    }

}
