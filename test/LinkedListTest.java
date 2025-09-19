package com.example.caexercise1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import org.junit.jupiter.api.Test;
import java.time.LocalDate; // Add this import

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void add() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        assertEquals(1, list.size());
        assertTrue(list.contains("Item 1"));
    }

    @Test
    void remove() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        list.add("Item 2");
        list.remove("Item 1");
        assertEquals(1, list.size());
        assertFalse(list.contains("Item 1"));
    }

    @Test
    void get() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        assertEquals("Item 1", list.get(0));
    }

    @Test
    void getHead() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        assertNotNull(list.getHead());
    }

    @Test
    void contains() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        assertTrue(list.contains("Item 1"));
        assertFalse(list.contains("Item 2"));
    }

    @Test
    void size() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        list.add("Item 2");
        assertEquals(2, list.size());
    }

    @Test
    void display() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Item 1");
        list.add("Item 2");

        list.display(); // Output will be printed to the console, no assert here
    }


    @Test
    void isEmpty() {
        LinkedList<String> list = new LinkedList<>();
        assertTrue(list.isEmpty());
        list.add("Item 1");
        assertFalse(list.isEmpty());
    }
}
