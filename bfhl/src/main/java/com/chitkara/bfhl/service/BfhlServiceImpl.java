package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of BfhlService containing all data processing logic.
 *
 * Rules:
 *  - Each element in data[] can be a string of one or more chars.
 *  - A string is a "number" if every character in it is a digit.
 *  - A string is an "alphabet" if every character in it is a letter.
 *  - Otherwise it's a "special character" entry.
 *  - Numbers are classified as odd or even based on their integer value.
 *  - Alphabets are returned in UPPERCASE.
 *  - sum = sum of all numeric values, returned as string ("0" if none).
 *  - concat_string: collect ALL individual alphabetical characters (from all
 *    elements), reverse their order, then apply alternating caps starting
 *    with UPPERCASE at index 0.
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    // ── Replace these with your own details ──────────────────────────────────
    private static final String FULL_NAME  = "rahul sharna";   // e.g. "john_doe"
    private static final String DOB        = "09062005";    // e.g. "17091999"
    private static final String EMAIL      = "rahul0861.be23@chitkara.edu,in";
    private static final String ROLL_NUMBER = "2310990861";
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> data = request.getData();

        List<String> oddNumbers       = new ArrayList<>();
        List<String> evenNumbers      = new ArrayList<>();
        List<String> alphabets        = new ArrayList<>();
        List<String> specialChars     = new ArrayList<>();
        long         numericSum       = 0;

        // Collect all individual alphabetical chars (preserving input order)
        // for concat_string computation.
        List<Character> allAlphaChars = new ArrayList<>();

        for (String token : data) {

            if (isNumber(token)) {
                // Classify as odd / even
                long value = Long.parseLong(token);
                if (value % 2 == 0) {
                    evenNumbers.add(token);
                } else {
                    oddNumbers.add(token);
                }
                numericSum += value;

            } else if (isAlphabet(token)) {
                // Uppercase the whole token and add to alphabets list
                alphabets.add(token.toUpperCase());

                // Collect individual chars for concat
                for (char c : token.toCharArray()) {
                    allAlphaChars.add(c);
                }

            } else {
                // Mixed or special-character token
                specialChars.add(token);

                // Still collect any alphabetical chars inside it
                for (char c : token.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphaChars.add(c);
                    }
                }
            }
        }

        String sum          = String.valueOf(numericSum);
        String concatString = buildConcatString(allAlphaChars);
        String userId       = FULL_NAME + "_" + DOB;

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(userId)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialChars)
                .sum(sum)
                .concatString(concatString)
                .build();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /**
     * Returns true if every character in the token is a digit (handles multi-digit).
     */
    private boolean isNumber(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Returns true if every character in the token is a letter.
     */
    private boolean isAlphabet(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * Builds concat_string:
     *  1. Collect all individual alphabetical characters from input (in order).
     *  2. Reverse that list.
     *  3. Apply alternating caps: index 0 → UPPER, index 1 → lower, index 2 → UPPER, …
     *
     * Example: input chars [a, R] → reverse [R, a] → "Ra"
     * Example: input chars [a, y, b] → reverse [b, y, a] → "ByA"
     * Example: input chars [A,B,C,D,D,O,E] → reverse [E,O,D,D,C,B,A] → "EoDdCbAa"
     */
    private String buildConcatString(List<Character> chars) {
        if (chars.isEmpty()) return "";

        // Reverse in-place
        List<Character> reversed = new ArrayList<>(chars);
        java.util.Collections.reverse(reversed);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reversed.size(); i++) {
            char c = reversed.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }
}
