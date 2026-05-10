package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilTest {

    @Test
    @DisplayName("Должен переворачивать буквы, оставляя не буквы на своих местах")
    void testReverseLettersWithMixedCharacters() {
        String result = StringUtil.reverseLetters("J@va the be$t!123");
        assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    @DisplayName("Должен возвращать пустую строку для пустого ввода")
    void testReverseLettersWithEmptyString() {
        String result = StringUtil.reverseLetters("");
        assertEquals("", result);
    }

    @Test
    @DisplayName("Должен возвращать пустую строку для null ввода")
    void testReverseLettersWithNull() {
        String result = StringUtil.reverseLetters(null);
        assertEquals("", result);
    }

    @Test
    @DisplayName("Должен переворачивать все буквы, когда присутствуют только буквы")
    void testReverseLettersOnlyLetters() {
        assertEquals("cba", StringUtil.reverseLetters("abc"));
        assertEquals("olleH", StringUtil.reverseLetters("Hello"));
        assertEquals("dlroW", StringUtil.reverseLetters("World"));
    }

    @Test
    @DisplayName("Должен оставлять строку без изменений, когда нет букв")
    void testReverseLettersNoLetters() {
        String result = StringUtil.reverseLetters("123!@#$%");
        assertEquals("123!@#$%", result);
    }

    @Test
    @DisplayName("Должен корректно обрабатывать строки из одного символа")
    void testReverseLettersSingleCharacter() {
        assertEquals("a", StringUtil.reverseLetters("a"));
        assertEquals("1", StringUtil.reverseLetters("1"));
        assertEquals("@", StringUtil.reverseLetters("@"));
    }

    @ParameterizedTest
    @DisplayName("Должен обрабатывать различные комбинации ввода")
    @CsvSource({
            "'Hello World', 'dlroW olleH'",
            "'a!b@c', 'c!b@a'",
            "'Java123', 'avaJ123'",
            "'Test', 'tseT'",
            "'J@va the be$t!123', 't@eb eht av$J!123'",
            "'abc def', 'fed cba'"
    })
    void testReverseLettersWithMultipleExamples(String input, String expected) {
        String result = StringUtil.reverseLetters(input);
        assertEquals(expected, result);
    }
}