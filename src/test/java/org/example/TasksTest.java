package org.example;

import org.junit.Assert;
import org.junit.Test;

public class TasksTest {

    // =================================
    @Test
    public void testAnagramCustom() {
        Task2Anagram task = new Task2Anagram();
        // Передаем лямбду для нашего интерфейса
        boolean result = task.isAnagramCustom("listen", "silent", (s1, s2) -> Task2Anagram.anagramLogic(s1, s2));
        Assert.assertTrue(result);
    }

    @Test
    public void testAnagramStandard() {
        Task2Anagram task = new Task2Anagram();
        // Передаем лямбду для стандартного BiPredicate
        boolean result = task.isAnagramStandard("hello", "world", (s1, s2) -> Task2Anagram.anagramLogic(s1, s2));
        Assert.assertFalse(result);
    }

    // ==================================
    @Test
    public void testEvenRemoverCustom() {
        Task12EvenRemover task = new Task12EvenRemover();
        int[] input = {1, 2, 3, 4, 5, 6};
        int[] expected = {1, 3, 5, 0, 0, 0};

        int[] actual = task.processCustom(input, (arr) -> Task12EvenRemover.removerLogic(arr));
        Assert.assertArrayEquals(expected, actual);
    }

    @Test
    public void testEvenRemoverStandard() {
        Task12EvenRemover task = new Task12EvenRemover();
        int[] input = {10, 21, 32, 43, 54};
        int[] expected = {21, 43, 0, 0, 0};

        int[] actual = task.processStandard(input, (arr) -> Task12EvenRemover.removerLogic(arr));
        Assert.assertArrayEquals(expected, actual);
    }

    // ==================================
    @Test
    public void testTimeConverterCustom() {
        Task28TimeConverter task = new Task28TimeConverter();
        String input = "07:05:45PM";
        String expected = "19:05:45";

        String actual = task.convertCustom(input, (time) -> Task28TimeConverter.timeLogic(time));
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void testTimeConverterStandard() {
        Task28TimeConverter task = new Task28TimeConverter();
        String input = "12:01:00AM";
        String expected = "00:01:00";

        String actual = task.convertStandard(input, (time) -> Task28TimeConverter.timeLogic(time));
        Assert.assertEquals(expected, actual);
    }
}