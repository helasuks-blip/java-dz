package org.example;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class AllTasksTest {


    @Test
    public void testTask10String() {
        String text = "aabbbcccc";
        int n = 2;
        // Если здесь Task10 красный, значит в Task10.java не указан package org.example;
        Map<Character, Integer> result = Task10.findTopNFrequentString(text, n);

        assertEquals(2, result.size());
        assertEquals(4, result.get('c'));
        assertEquals(3, result.get('b'));
    }

    @Test
    public void testTask10Stream() {
        String text = "aabbbcccc";
        int n = 2;
        Map<Character, Integer> result = Task10.findTopNFrequentStream(text, n);

        assertEquals(2, result.size());
        assertEquals(4, result.get('c'));
        assertEquals(3, result.get('b'));
    }


    @Test
    public void testVariantCPasswordString() {
        assertTrue(TaskC.isStrongPasswordString("StrongPass_123"));
        assertTrue(TaskC.isStrongPasswordString("A1b2C3d4E5"));

        assertFalse(TaskC.isStrongPasswordString("Short_1A"));
        assertFalse(TaskC.isStrongPasswordString("NoDigitsHere_A"));
        assertFalse(TaskC.isStrongPasswordString("nodigitshere_a1"));
        assertFalse(TaskC.isStrongPasswordString("ValidPass_123!"));
    }

    @Test
    public void testVariantCPasswordStream() {
        assertTrue(TaskC.isStrongPasswordStream("StrongPass_123"));
        assertTrue(TaskC.isStrongPasswordStream("A1b2C3d4E5"));

        assertFalse(TaskC.isStrongPasswordStream("Short_1A"));
        assertFalse(TaskC.isStrongPasswordStream("NoDigitsHere_A"));
        assertFalse(TaskC.isStrongPasswordStream("nodigitshere_a1"));
        assertFalse(TaskC.isStrongPasswordStream("ValidPass_123!"));
    }

   

    @Test
    public void testVariantAReplaceString() {
        String text = "Привет мир java";
        assertEquals("Пр*вет ми* ja*a", TaskA.replaceKthLetterString(text, 3, '*'));
        assertEquals("Привет мир", TaskA.replaceKthLetterString("Привет мир", 10, '*'));
    }

    @Test
    public void testVariantAReplaceStream() {
        String text = "Привет мир java";
        assertEquals("Пр*вет ми* ja*a", TaskA.replaceKthLetterStream(text, 3, '*'));
        assertEquals("Привет мир", TaskA.replaceKthLetterStream("Привет мир", 10, '*'));
    }
}