package com.Acorn;

import java.util.*;

public class interviewPractise {
    private StringBuilder text;
    private Stack<String> history;

    public interviewPractise() {
        text = new StringBuilder();
        history = new Stack<>();
    }

    // Append text
    public void append(String newText) {
        history.push(text.toString());  // Save current state for undo
        text.append(newText);
    }

    // Delete last k characters
    public void delete(int k) {
        history.push(text.toString());  // Save current state for undo
        int len = text.length();
        text.delete(len - k, len);
    }

    // Undo last operation
    public void undo() {
        if (!history.isEmpty()) {
            text = new StringBuilder(history.pop());
        }
    }

    // Print current text
    public void print() {
        System.out.println(text.toString());
    }

    // Main method for demonstration
    public static void main(String[] args) {
    	interviewPractise editor = new interviewPractise();

    	
        editor.append("Hello");
        editor.print();   // Output: Hello

        editor.append(" World");
        editor.print();   // Output: Hello World

        editor.delete(6);
        editor.print();   // Output: Hello

        editor.undo();
        editor.print();   // Output: Hello World

        editor.undo();
        editor.print();   // Output: Hello

        editor.undo();
        editor.print();   // Output: (empty)
    }
}
