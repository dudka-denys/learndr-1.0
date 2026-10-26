package com.learndr.learndr.vocabulary.application.service;

import com.learndr.learndr.vocabulary.application.dto.result.WordOutput;
import com.learndr.learndr.vocabulary.domain.repository.WordRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.learndr.learndr.vocabulary.application.dto.command.UpdateWordCommand;
import com.learndr.learndr.vocabulary.domain.entity.Word;
import com.learndr.learndr.vocabulary.domain.entity.WordId;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
public class VerifyUpdatingWord {

  @Mock
  WordRepository wordRepository;

  @InjectMocks
  UpdateWordService updateWordService;

  @Test
  void shouldProperlyUpdateLearned() {
    WordId wordId = new WordId(1);
    Word existingWord = new Word(
            wordId,
            "qwe",
            "asd",
            null,
            true
    );

    UpdateWordCommand notLearendWord = new UpdateWordCommand(new WordId(1),
        "peuImporte",
            "also",
            "asd",
            false);
    when(wordRepository.findById(wordId)).thenReturn(existingWord);
    when(wordRepository.save(existingWord)).thenReturn(existingWord);

    WordOutput res = updateWordService.execute(notLearendWord);

    
  }

}
