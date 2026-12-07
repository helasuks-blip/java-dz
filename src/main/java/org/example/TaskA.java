package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TaskA {

    public static String replaceKthLetterString(String text, int k, char replacement) {
        Pattern pattern = Pattern.compile("\\b\\w+\\b", Pattern.UNICODE_CHARACTER_CLASS);
        Matcher matcher = pattern.matcher(text);
        StringBuilder result = new StringBuilder();
        int lastEnd = 0;

        while (matcher.find()) {
            result.append(text, lastEnd, matcher.start());
            String word = matcher.group();

            if (word.length() >= k) {
                char[] chars = word.toCharArray();
                chars[k - 1] = replacement;
                result.append(new String(chars));
            } else {
                result.append(word);
            }
            lastEnd = matcher.end();
        }
        result.append(text.substring(lastEnd));
        return result.toString();
    }

    public static String replaceKthLetterStream(String text, int k, char replacement) {
        return Pattern.compile("(\\b\\w+\\b)|(\\W+)", Pattern.UNICODE_CHARACTER_CLASS)
                .matcher(text)
                .results()
                .map(matchResult -> {
                    String token = matchResult.group();
                    if (matchResult.group(1) != null) {
                        if (token.length() >= k) {
                            return token.substring(0, k - 1) + replacement + token.substring(k);
                        }
                        return token;
                    }
                    return token;
                })
                .collect(Collectors.joining());
    }
}