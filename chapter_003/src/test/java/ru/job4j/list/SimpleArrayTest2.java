package ru.job4j.list;

import org.junit.jupiter.api.Test;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleArrayTest2 {

    @Test
    public void whenAddThenGet() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        String rsl = array.get(0);
        assertEquals("first", rsl);
    }

    @Test
    public void whenAddThenIt() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        String rsl = array.iterator().next();
        assertEquals("first", rsl);
    }

    @Test
    public void whenGetEmpty() {
        SimpleArray<String> array = new SimpleArray<>();
        assertThrows(NoSuchElementException.class, () -> array.get(0));
    }

    @Test
    public void whenGetOutBound() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        assertThrows(NoSuchElementException.class, () -> array.get(1));
    }

    @Test
    public void whenGetEmptyFromIt() {
        SimpleArray<String> array = new SimpleArray<>();
        assertThrows(NoSuchElementException.class, () -> array.iterator().next());
    }

    @Test
    public void whenCorruptedIt() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        Iterator<String> it = array.iterator();
        array.add("second");
        assertThrows(ConcurrentModificationException.class, it::next);
    }
}
