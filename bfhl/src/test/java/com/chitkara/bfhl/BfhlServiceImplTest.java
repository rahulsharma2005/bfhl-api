package com.chitkara.bfhl;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for BfhlServiceImpl covering:
 *  - Example A, B, C from the problem statement
 *  - Edge cases: empty array, all special chars, large numbers, negative-like inputs
 */
class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ── Example A ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example A: mixed input with number, letters, special char")
    void testExampleA() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("a", "1", "334", "4", "R", "$"));

        BfhlResponse response = service.processData(request);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getOddNumbers()).containsExactly("1");
        assertThat(response.getEvenNumbers()).containsExactly("334", "4");
        assertThat(response.getAlphabets()).containsExactly("A", "R");
        assertThat(response.getSpecialCharacters()).containsExactly("$");
        assertThat(response.getSum()).isEqualTo("339");
        assertThat(response.getConcatString()).isEqualTo("Ra");
    }

    // ── Example B ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example B: multiple evens, odds, and special chars")
    void testExampleB() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        BfhlResponse response = service.processData(request);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getOddNumbers()).containsExactly("5");
        assertThat(response.getEvenNumbers()).containsExactly("2", "4", "92");
        assertThat(response.getAlphabets()).containsExactly("A", "Y", "B");
        assertThat(response.getSpecialCharacters()).containsExactly("&", "-", "*");
        assertThat(response.getSum()).isEqualTo("103");
        assertThat(response.getConcatString()).isEqualTo("ByA");
    }

    // ── Example C ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example C: multi-character alphabet tokens only")
    void testExampleC() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("A", "ABCD", "DOE"));

        BfhlResponse response = service.processData(request);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getEvenNumbers()).isEmpty();
        assertThat(response.getAlphabets()).containsExactly("A", "ABCD", "DOE");
        assertThat(response.getSpecialCharacters()).isEmpty();
        assertThat(response.getSum()).isEqualTo("0");
        assertThat(response.getConcatString()).isEqualTo("EoDdCbAa");
    }

    // ── Edge cases ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Empty data array returns zeroed response")
    void testEmptyArray() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of());

        BfhlResponse response = service.processData(request);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getEvenNumbers()).isEmpty();
        assertThat(response.getAlphabets()).isEmpty();
        assertThat(response.getSpecialCharacters()).isEmpty();
        assertThat(response.getSum()).isEqualTo("0");
        assertThat(response.getConcatString()).isEqualTo("");
    }

    @Test
    @DisplayName("Only special characters")
    void testOnlySpecialChars() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("@", "#", "!"));

        BfhlResponse response = service.processData(request);

        assertThat(response.getSpecialCharacters()).containsExactly("@", "#", "!");
        assertThat(response.getSum()).isEqualTo("0");
        assertThat(response.getConcatString()).isEqualTo("");
    }

    @Test
    @DisplayName("Only even numbers")
    void testOnlyEvenNumbers() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("2", "4", "100"));

        BfhlResponse response = service.processData(request);

        assertThat(response.getEvenNumbers()).containsExactly("2", "4", "100");
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getSum()).isEqualTo("106");
    }

    @Test
    @DisplayName("Single alphabet returns single uppercase concat")
    void testSingleAlphabet() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("z"));

        BfhlResponse response = service.processData(request);

        assertThat(response.getAlphabets()).containsExactly("Z");
        assertThat(response.getConcatString()).isEqualTo("Z");
    }

    @Test
    @DisplayName("Numbers returned as strings, not parsed differently")
    void testNumbersAsStrings() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("007", "0"));

        BfhlResponse response = service.processData(request);

        // "007" numerically is 7 (odd), "0" is even
        assertThat(response.getOddNumbers()).containsExactly("007");
        assertThat(response.getEvenNumbers()).containsExactly("0");
        assertThat(response.getSum()).isEqualTo("7");
    }
}
