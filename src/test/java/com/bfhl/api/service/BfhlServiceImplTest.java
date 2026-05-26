package com.bfhl.api.service;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BfhlServiceImpl}.
 */
class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ─────────────────────────────────────────────
    // Example A: ["a", "1", "334", "4", "R", "$"]
    // ─────────────────────────────────────────────
    @Test
    @DisplayName("Example A — mixed data with letters, numbers, and special chars")
    void testExampleA() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("uday_bhargav_08012006", response.getUserId());
        assertEquals("udaybhargav230978@acropolis.in", response.getEmail());
        assertEquals("0827CD231073", response.getRollNumber());

        assertEquals(List.of("1"), response.getOddNumbers());
        assertEquals(List.of("334", "4"), response.getEvenNumbers());
        assertEquals(List.of("A", "R"), response.getAlphabets());
        assertEquals(List.of("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    // ─────────────────────────────────────────────────────────────
    // Example B: ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
    // ─────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Example B — multiple special characters and numbers")
    void testExampleB() {
        BfhlRequest request = new BfhlRequest(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(List.of("5"), response.getOddNumbers());
        assertEquals(List.of("2", "4", "92"), response.getEvenNumbers());
        assertEquals(List.of("A", "Y", "B"), response.getAlphabets());
        assertEquals(List.of("&", "-", "*"), response.getSpecialCharacters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    // ─────────────────────────────────────────────
    // Example C: ["A", "ABCD", "DOE"]
    // ─────────────────────────────────────────────
    @Test
    @DisplayName("Example C — only multi-char alphabetic entries")
    void testExampleC() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("A", "ABCD", "DOE"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Collections.emptyList(), response.getOddNumbers());
        assertEquals(Collections.emptyList(), response.getEvenNumbers());
        assertEquals(List.of("A", "ABCD", "DOE"), response.getAlphabets());
        assertEquals(Collections.emptyList(), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    // ─────────────────────────────────────────────
    // Edge cases
    // ─────────────────────────────────────────────
    @Test
    @DisplayName("Empty data array should return empty results")
    void testEmptyData() {
        BfhlRequest request = new BfhlRequest(Collections.emptyList());
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    @DisplayName("Only numbers — no alphabets or special chars")
    void testOnlyNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("1", "2", "3", "100"));
        BfhlResponse response = service.processData(request);

        assertEquals(List.of("1", "3"), response.getOddNumbers());
        assertEquals(List.of("2", "100"), response.getEvenNumbers());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("106", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    @DisplayName("Only alphabets — no numbers or special chars")
    void testOnlyAlphabets() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("hello", "world"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(List.of("HELLO", "WORLD"), response.getAlphabets());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        // chars: h,e,l,l,o,w,o,r,l,d → reversed: d,l,r,o,w,o,l,l,e,h
        // alternating: D,l,R,o,W,o,L,l,E,h
        assertEquals("DlRoWoLlEh", response.getConcatString());
    }

    @Test
    @DisplayName("Only special characters")
    void testOnlySpecialChars() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("@", "#", "!", "a1"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(List.of("@", "#", "!", "a1"), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    @DisplayName("Zero is classified as even")
    void testZeroIsEven() {
        BfhlRequest request = new BfhlRequest(List.of("0"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.getOddNumbers().isEmpty());
        assertEquals(List.of("0"), response.getEvenNumbers());
        assertEquals("0", response.getSum());
    }

    @Test
    @DisplayName("Large numbers are handled correctly")
    void testLargeNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("999999999", "1000000000"));
        BfhlResponse response = service.processData(request);

        assertEquals(List.of("999999999"), response.getOddNumbers());
        assertEquals(List.of("1000000000"), response.getEvenNumbers());
        assertEquals("1999999999", response.getSum());
    }
}
