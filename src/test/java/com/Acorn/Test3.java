package com.Acorn;

import java.util.Stack;

public class Test3 {
public static void main (String[] args) {
	 StringBuilder text = new StringBuilder();
     Stack<String> history = new Stack<>();
  // Append "Hello"
     history.push(text.toString());
     text.append("Hello");

     // Append " World"
     history.push(text.toString());
     text.append(" World");

     // Delete last 6 characters (" World")
     history.push(text.toString());
     text.delete(text.length() - 6, text.length());

     // Undo (brings back "Hello World")
     text = new StringBuilder(history.pop());

     // Undo again (brings back "Hello")
     text = new StringBuilder(history.pop());

     // Print final text
     System.out.println("Final text: " + text);
	 
}
}
