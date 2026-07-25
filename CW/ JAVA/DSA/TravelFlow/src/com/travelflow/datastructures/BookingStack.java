package com.travelflow.datastructures;

import com.travelflow.model.Booking;

/**
 * Array-based stack for undo operations on bookings.
 *
 * DSA: Stacks (M4 – CO4)
 * Used for: Undo last booking or cancellation operation.
 */
public class BookingStack {

    private Booking[] stack;
    private String[] actionTypes; // "BOOK" or "CANCEL" paired with each booking
    private int top;
    private int capacity;

    public BookingStack(int capacity) {
        this.capacity = capacity;
        this.stack = new Booking[capacity];
        this.actionTypes = new String[capacity];
        this.top = -1;
    }

    /**
     * Pushes a booking along with the action type onto the stack.
     * @param booking the booking involved
     * @param actionType "BOOK" or "CANCEL"
     */
    public void push(Booking booking, String actionType) {
        if (top == capacity - 1) {
            // Resize
            int newCap = capacity * 2;
            Booking[] newStack = new Booking[newCap];
            String[] newActions = new String[newCap];
            System.arraycopy(stack, 0, newStack, 0, capacity);
            System.arraycopy(actionTypes, 0, newActions, 0, capacity);
            stack = newStack;
            actionTypes = newActions;
            capacity = newCap;
        }
        top++;
        stack[top] = booking;
        actionTypes[top] = actionType;
    }

    /** Pops the top booking. Returns null if empty. */
    public Booking pop() {
        if (top == -1) return null;
        Booking b = stack[top];
        stack[top] = null;
        actionTypes[top] = null;
        top--;
        return b;
    }

    /** Peeks at the top booking. */
    public Booking peek() {
        if (top == -1) return null;
        return stack[top];
    }

    /** Returns the action type of the top element. */
    public String peekActionType() {
        if (top == -1) return null;
        return actionTypes[top];
    }

    /** Checks if stack is empty. */
    public boolean isEmpty() { return top == -1; }

    /** Returns current size. */
    public int size() { return top + 1; }

    /** Displays the stack from top to bottom. */
    public void display() {
        if (top == -1) {
            System.out.println("  (stack is empty)");
            return;
        }
        System.out.println("  --- Top of Undo Stack ---");
        for (int i = top; i >= 0; i--) {
            System.out.println("  [" + actionTypes[i] + "] " + stack[i]);
        }
        System.out.println("  --- Bottom ---");
    }
}