package com.falkenberg.family_guy;

import com.falkenberg.family_guy.service.CharacterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CharacterServiceTest {

    @Autowired
    CharacterService characterServiceMock;

    @Mock
    List<CharacterDto> characterDtoList;

    @BeforeEach
    public void setUp(){
    }



    @Test
    void shouldListAllCharacter(){

        CharacterDto characterDto = mock(CharacterDto.class);

        boolean ifAdded = characterDtoList.add(characterDto);

        assertThat(ifAdded).isFalse();

    }


}
