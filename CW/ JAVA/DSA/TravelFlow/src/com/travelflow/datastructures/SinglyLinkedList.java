package com.travelflow.datastructures;

/**
 * Generic singly linked list.
 *
 * DSA: Linked Lists (M3 – CO3)
 * Used for: booking history per user, passenger lists per route.
 */
public class SinglyLinkedList<T> {

    /** Internal node class */
    public static class Node<T> {
        public T data;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    /** Adds element at the beginning. O(1) */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /** Adds element at the end. O(n) */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> curr = head;
            while (curr.next != null) curr = curr.next;
            curr.next = newNode;
        }
        size++;
    }

    /** Removes and returns first element. O(1) */
    public T removeFirst() {
        if (head == null) return null;
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }

    /** Removes and returns last element. O(n) */
    public T removeLast() {
        if (head == null) return null;
        if (head.next == null) {
            T data = head.data;
            head = null;
            size--;
            return data;
        }
        Node<T> curr = head;
        while (curr.next.next != null) curr = curr.next;
        T data = curr.next.data;
        curr.next = null;
        size--;
        return data;
    }

    /** Gets element at index. O(n) */
    public T get(int index) {
        if (index < 0 || index >= size) return null;
        Node<T> curr = head;
        for (int i = 0; i < index; i++) curr = curr.next;
        return curr.data;
    }

    /** Returns current size. */
    public int size() { return size; }

    /** Checks if list is empty. */
    public boolean isEmpty() { return size == 0; }

    /** Displays all elements. */
    public void display() {
        if (head == null) {
            System.out.println("  (empty)");
            return;
        }
        Node<T> curr = head;
        int idx = 0;
        while (curr != null) {
            System.out.println("  [" + idx + "] " + curr.data);
            curr = curr.next;
            idx++;
        }
    }

    /** Returns head node (for iteration). */
    public Node<T> getHead() { return head; }
}