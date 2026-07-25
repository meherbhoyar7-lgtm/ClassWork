package com.travelflow.datastructures;

/**
 * Generic doubly linked list.
 *
 * DSA: Linked Lists (M3 – CO3)
 * Used for: waitlists (forward/backward traversal), LRU cache.
 */
public class DoublyLinkedList<T> {

    /** Internal node class */
    public static class Node<T> {
        public T data;
        public Node<T> prev;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /** Adds element at the beginning. O(1) */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /** Adds element at the end. O(1) */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /** Removes and returns first element. O(1) */
    public T removeFirst() {
        if (head == null) return null;
        T data = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return data;
    }

    /** Removes and returns last element. O(1) */
    public T removeLast() {
        if (tail == null) return null;
        T data = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return data;
    }

    /** Removes a specific node directly. O(1) if node reference is known. */
    public void removeNode(Node<T> node) {
        if (node == null) return;
        if (node == head) { removeFirst(); return; }
        if (node == tail) { removeLast(); return; }
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }

    /** Returns head node. */
    public Node<T> getHead() { return head; }

    /** Returns tail node. */
    public Node<T> getTail() { return tail; }

    /** Returns current size. */
    public int size() { return size; }

    /** Checks if list is empty. */
    public boolean isEmpty() { return size == 0; }

    /** Displays all elements forward. */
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

    /** Displays all elements in reverse. */
    public void displayReverse() {
        if (tail == null) {
            System.out.println("  (empty)");
            return;
        }
        Node<T> curr = tail;
        int idx = size - 1;
        while (curr != null) {
            System.out.println("  [" + idx + "] " + curr.data);
            curr = curr.prev;
            idx--;
        }
    }
}