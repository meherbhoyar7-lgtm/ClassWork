package com.travelflow.datastructures;

import com.travelflow.model.Route;

/**
 * Min-heap of Route objects ordered by price.
 *
 * DSA: Heaps & Priority Queues (M5 – CO5)
 * Used for: Finding Top-K cheapest travel options.
 */
public class MinHeap {

    private Route[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Route[capacity];
        this.size = 0;
    }

    /** Inserts a route into the min-heap. */
    public void insert(Route route) {
        if (size == capacity) {
            resize();
        }
        heap[size] = route;
        siftUp(size);
        size++;
    }

    /** Extracts (removes) the route with the minimum price. */
    public Route extractMin() {
        if (size == 0) return null;
        Route min = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        if (size > 0) siftDown(0);
        return min;
    }

    /** Peeks at the minimum-price route. */
    public Route peek() {
        if (size == 0) return null;
        return heap[0];
    }

    /** Returns current size. */
    public int size() { return size; }

    /** Checks if heap is empty. */
    public boolean isEmpty() { return size == 0; }

    // -------- Internal helpers --------

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap[idx].getPrice() < heap[parent].getPrice()) {
                swap(idx, parent);
                idx = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int idx) {
        while (true) {
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;
            int smallest = idx;
            if (left < size && heap[left].getPrice() < heap[smallest].getPrice()) {
                smallest = left;
            }
            if (right < size && heap[right].getPrice() < heap[smallest].getPrice()) {
                smallest = right;
            }
            if (smallest != idx) {
                swap(idx, smallest);
                idx = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Route tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    private void resize() {
        int newCap = capacity * 2;
        Route[] newHeap = new Route[newCap];
        System.arraycopy(heap, 0, newHeap, 0, capacity);
        heap = newHeap;
        capacity = newCap;
    }
}