package com.todoapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoItemTest {

    @Test
    void testTodoItemCreation() {
        TodoItem item = new TodoItem("Buy milk");
        assertEquals("Buy milk", item.getDescription());
        assertFalse(item.isCompleted());
    }

    @Test
    void testTodoItemCompletion() {
        TodoItem item = new TodoItem("Walk dog");
        item.setCompleted(true);
        assertTrue(item.isCompleted());
    }
}
