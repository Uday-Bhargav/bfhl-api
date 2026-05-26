package com.bfhl.api.service;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementation of {@link BfhlService}.
 * Classifies input data into numbers (odd/even), alphabets, and special characters.
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "uday_bhargav_08012006";
    private static final String EMAIL = "udaybhargav230978@acropolis.in";
    private static final String ROLL_NUMBER = "0827CD231073";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;

        for (String item : data) {
            if (item == null || item.isEmpty()) {
                continue;
            }

            if (isNumeric(item)) {
                // Classify as odd or even
                long number = Long.parseLong(item);
                sum += number;
                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabetic(item)) {
                // Convert to uppercase and add to alphabets
                alphabets.add(item.toUpperCase());
            } else {
                // Everything else is a special character
                specialCharacters.add(item);
            }
        }

        // Build the concat_string
        String concatString = buildConcatString(data);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString)
                .build();
    }

    /**
     * Checks if a string is a valid integer (all digits, with optional leading sign).
     */
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if a string is purely alphabetical (A-Z, a-z).
     */
    private boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Extracts all individual alphabetical characters from alphabet entries,
     * reverses them, and applies alternating caps (upper, lower, upper, ...).
     *
     * Example: ["A", "ABCD", "DOE"] → chars: A,A,B,C,D,D,O,E
     *          reversed: E,O,D,D,C,B,A,A
     *          alternating caps: E,o,D,d,C,b,A,a → "EoDdCbAa"
     */
    private String buildConcatString(List<String> data) {
        // Collect all individual alphabetical characters from alphabetic entries
        List<Character> allChars = new ArrayList<>();
        for (String item : data) {
            if (item != null && isAlphabetic(item)) {
                for (char c : item.toCharArray()) {
                    allChars.add(c);
                }
            }
        }

        // Reverse the list
        Collections.reverse(allChars);

        // Apply alternating caps: index 0 → upper, index 1 → lower, ...
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < allChars.size(); i++) {
            char c = allChars.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }

        return sb.toString();
    }
}
