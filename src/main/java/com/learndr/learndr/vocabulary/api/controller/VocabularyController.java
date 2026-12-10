package com.learndr.learndr.vocabulary.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

import com.learndr.learndr.vocabulary.application.dto.command.*;
import com.learndr.learndr.vocabulary.application.dto.query.*;
import com.learndr.learndr.vocabulary.application.port.in.*;
import com.learndr.learndr.vocabulary.domain.entity.WordId;
import com.learndr.learndr.vocabulary.api.dto.request.*;
import com.learndr.learndr.vocabulary.api.dto.response.*;
import com.learndr.learndr.vocabulary.api.mapper.*;

@RestController
@Validated
public class VocabularyController {
  private final AddWordUseCase AddWordUseCase;
  private final GetWordsPageUseCase getWordsPageUseCase;
  private final DeleteWordUseCase deleteWordUseCase;
  private final UpdateWordUseCase updateWordUseCase;

  public VocabularyController(
      AddWordUseCase AddWordUseCase,
      GetWordsPageUseCase GetWordsPageUseCase,
      DeleteWordUseCase DeleteWordUseCase,
      UpdateWordUseCase UpdateWordUseCase) {
    this.AddWordUseCase = AddWordUseCase;
    this.getWordsPageUseCase = GetWordsPageUseCase;
    this.deleteWordUseCase = DeleteWordUseCase;
    this.updateWordUseCase = UpdateWordUseCase;
  }

  // http://localhost:8081/api/words?page=0&size=20&sort=createdAt,desc&searchSubStr=english&isLearned=false
  @GetMapping("/api/words")
  public ResponseEntity<WordsPageDtoResponse> getWords(
      @Min(0) @Max(200) @RequestParam int page,
      @Min(0) @Max(200) @RequestParam int size,
      @RequestParam(required = false) String sort,
      @RequestParam(required = false) String searchSubStr,
      @RequestParam(required = false) Boolean isLearned) {
    GetWordsPageQuery query = new GetWordsPageQuery(page, size, sort, searchSubStr, isLearned);
    WordsPageDtoResponse response = WordsPageDtoMapper.toDTO(getWordsPageUseCase.execute(query));
    return ResponseEntity.ok(response);
  }

  @PostMapping("/api/words")
  public ResponseEntity<WordResponseDto> createWord(@Valid @RequestBody CreateWordRequestDto req) {
    AddWordCommand command = new AddWordCommand(
        req.word(),
        req.meaning(),
        req.context());

    WordResponseDto response = WordApiMapper.toWordResponseDTO(AddWordUseCase.execute(command));

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @DeleteMapping("/api/words/{id}")
  public ResponseEntity<Integer> deleteWord(@PathVariable @Positive long id) {
    deleteWordUseCase.execute(new DeleteWordCommand(id));
    return ResponseEntity.status(204).build();
  }

  @PatchMapping("api/words/{id}")
  public ResponseEntity<WordResponseDto> updateWord(@PathVariable String id,
      @RequestBody UpdateWordRequestDto req) {
    UpdateWordCommand cmd = new UpdateWordCommand(
        new WordId(Integer.parseInt(id)),
        req.word(),
        req.meaning(),
        req.context(),
        req.isLearned());

    WordResponseDto wordResponseDto = WordApiMapper.toWordResponseDTO(updateWordUseCase.execute(cmd));
    return ResponseEntity.ok(wordResponseDto);
  }
}