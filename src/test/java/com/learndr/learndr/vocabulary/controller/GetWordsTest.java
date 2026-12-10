package com.learndr.learndr.vocabulary.controller;

import com.learndr.learndr.vocabulary.api.controller.VocabularyController;
import com.learndr.learndr.vocabulary.application.dto.query.GetWordsPageQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Transactional
@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
public class GetWordsTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    private Long userId;

    @BeforeEach
    void setUp() {
    Long roleId = jdbc.queryForObject(
            "INSERT INTO roles (code, name) VALUES ('test_user', 'test_user') " +
                    "RETURNING \"idRole\"", Long.class);
    userId = jdbc.queryForObject(
            "INSERT INTO users (\"userName\", email, \"preferredLocale\", \"passwordHash\", \"fkRoleId\") " +
                    "VALUES ('test_user', 'test_mail', 'ua', 'test_hash', ?) RETURNING \"idUser\"", Long.class, roleId);
    jdbc.update("DELETE FROM words");
    insertWord("word", "meaning", true, Instant.parse("2026-01-14T10:33:00Z"));
    insertWord("deuxieme-word", "deuxieme-meaning", false, Instant.parse("2026-01-14T10:33:01Z"));
    insertWord("third_word", "third_meaning", true, Instant.parse("2026-01-14T10:33:02Z"));
    }

    private void insertWord(String word, String meaning, boolean isLearned, Instant createdAt) {
        jdbc.update("""
                INSERT INTO words (
                word, meaning, "learnProgressPercentage", "isLearned", "createdAt", "fkUserId") 
                VALUES (?,?,?,?, ?, ?)"""
                , word, meaning, isLearned ? 100 : 0, isLearned, Timestamp.from(createdAt), userId);
    }
    @Test
    void shouldReturnNewAddedWords() throws Exception {
        mockMvc.perform(get("/api/words")
                .param("page", "0")
                .param("size", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.wordsDto.length()").value(3))
                .andExpect(jsonPath("$.wordsDto[2].word").value("word"))
                .andExpect(jsonPath("$.wordsDto[2].createdAt").value("2026-01-14T10:33:00Z"))
                .andExpect(jsonPath("$.wordsDto[1].word").value("deuxieme-word"))
                .andExpect(jsonPath("$.wordsDto[1].isLearned").value(false))
                .andExpect(jsonPath("$.wordsDto[0].word").value("third_word"));
    }

    @Test
    void paginationCalculatedConsistently() throws Exception{
        mockMvc.perform(get("api/words")
                .param("page", "0")
                .param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.hasPrevious").value(false))
                .andExpect(jsonPath("$.hasNext").value(true))
                .andExpect(jsonPath("$.totalElements").value(3));
        ;
    }

}
