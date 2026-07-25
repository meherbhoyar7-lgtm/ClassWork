package com.travelflow.datastructures;

/**
 * Stack of strings for admin navigation history.
 *
 * DSA: Stacks (M4 – CO4)
 * Used for: Browser-like back navigation for admin workflow.
 */
public class NavigationStack {

    private String[] stack;
    private int top;
    private int capacity;

    public NavigationStack(int capacity) {
        this.capacity = capacity;
        this.stack = new String[capacity];
        this.top = -1;
    }

    /** Push a page name onto navigation history. */
    public void push(String page) {
        if (top == capacity - 1) {
            int newCap = capacity * 2;
            String[] newStack = new String[newCap];
            System.arraycopy(stack, 0, newStack, 0, capacity);
            stack = newStack;
            capacity = newCap;
        }
        stack[++top] = page;
    }

    /** Pop the most recent page (go back). Returns null if empty. */
    public String pop() {
        if (top == -1) return null;
        String page = stack[top];
        stack[top] = null;
        top--;
        return page;
    }

    /** Peek at the current page. */
    public String peek() {
        if (top == -1) return null;
        return stack[top];
    }

    /** Checks if stack is empty. */
    public boolean isEmpty() { return top == -1; }

    /** Returns current size. */
    public int size() { return top + 1; }

    /** Displays navigation history from current to oldest. */
    public void display() {
        if (top == -1) {
            System.out.println("  (no navigation history)");
            return;
        }
        System.out.println("  --- Current Page ---");
        for (int i = top; i >= 0; i--) {
            System.out.println("  " + (top - i + 1) + ". " + stack[i]);
        }
        System.out.println("  --- Oldest ---");
    }
}