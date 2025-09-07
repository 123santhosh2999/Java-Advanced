package javaadvanced;

import java.util.Stack;

class IntegerStack {
    private Stack<Integer> stack = new Stack<>();

    // Method to push element onto stack
    public void pushElement(int element) {
        stack.push(element);
        System.out.println("Pushed: " + element);
    }

    // Method to pop element from stack
    public void popElement() {
        if (!stack.isEmpty()) {
            int removed = stack.pop();
            System.out.println("Popped: " + removed);
        } else {
            System.out.println("Stack is empty! Cannot pop.");
        }
    }

    // Method to check if stack is empty
    public void checkEmpty() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty. Current elements: " + stack);
        }
    }
}

public class StackDemo {
    public static void main(String[] args) {
        IntegerStack s = new IntegerStack();

        s.checkEmpty(); // Initially empty
        s.pushElement(10);
        s.pushElement(20);
        s.pushElement(30);

        s.checkEmpty(); // Now not empty

        s.popElement();
        s.popElement();
        s.popElement();
        s.popElement(); // Extra pop → handled safely
    }
}

