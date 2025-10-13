package com.falkenberg.family_guy;

import com.falkenberg.family_guy.controller.CharacterController;
import com.falkenberg.family_guy.service.CharacterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CharacterControllerTest {

    @Mock
    CharacterService characterService;

    @InjectMocks
    CharacterController characterController;

    @Test
    void addCharacter_ReturnCreatedReponse_WhenRequestIsValid(){

        CharacterDto characterDto = new CharacterDto();

        ResponseEntity<Void> response = characterController.addCharacter(characterDto);

        assertEquals(HttpStatus.CREATED,response.getStatusCode());

    }



}
