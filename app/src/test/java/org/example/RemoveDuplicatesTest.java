package org.example;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class RemoveDuplicatesTest {
    @Test 
    public void testEmptyList() {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);
        assertEquals(0, result.size());
    }

    @Test
    public void testSingleElement() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);
        assertEquals(1, result.size());
        assertTrue(result.contains(1));
    }

    @Test
    public void testNoDuplicates() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);
        assertEquals(3, result.size());
    }

    @Test
    public void testWithDuplicates() {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("A");
        list.add("B");

        ArrayList<String> result = RemoveDuplicates.removeDuplicates(list);
        assertEquals(2, result.size());
        assertTrue(result.contains("A"));
        assertTrue(result.contains("B"));
    }
}