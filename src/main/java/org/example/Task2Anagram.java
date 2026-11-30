package org.example;

import java.util.Arrays;
import java.util.function.BiPredicate;

public class Task2Anagram {

    //  СВОЙ интерфейс
    public boolean isAnagramCustom(String s1, String s2, MyChecker<String, String> checker) {
        return checker.check(s1, s2);
    }

    // СТАНДАРТНЫЙ интерфейс BiPredicate
    public boolean isAnagramStandard(String s1, String s2, BiPredicate<String, String> checker) {
        return checker.test(s1, s2);
    }

    // Вспомогательная логика (сортировка букв)
    public static boolean anagramLogic(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        if (s1.length() != s2.length()) return false;
        char[] a1 = s1.toLowerCase().toCharArray();
        char[] a2 = s2.toLowerCase().toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        return Arrays.equals(a1, a2);
    }
}