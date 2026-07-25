package com.travelflow.datastructures;

/**
 * Stack Implementation for Undo/Redo Operations
 * Used to maintain booking action history
 */
public class Stack<T> {
    
    private Node<T> top;
    private int size;
    
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    public Stack() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Push element onto stack - O(1)
     */
    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
        size++;
    }
    
    /**
     * Pop element from stack - O(1)
     */
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }
    
    /**
     * Peek at top element - O(1)
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }
    
    /**
     * Check if stack is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Get stack size
     */
    public int size() {
        return size;
    }
    
    /**
     * For printing operations history
     */
    public void printAll() {
        Node<T> current = top;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.data.toString());
            current = current.next;
            count++;
        }
    }
}
