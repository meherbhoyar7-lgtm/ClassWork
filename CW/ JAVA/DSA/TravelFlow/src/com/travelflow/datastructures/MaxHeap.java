package com.travelflow.datastructures;

import com.travelflow.model.ServiceRequest;

/**
 * Max-heap of ServiceRequest objects ordered by priority.
 *
 * DSA: Heaps & Priority Queues (M5 – CO5)
 * Used for: Emergency/premium booking prioritization.
 */
public class MaxHeap {

    private ServiceRequest[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new ServiceRequest[capacity];
        this.size = 0;
    }

    /** Inserts a com.travelflow.service request into the max-heap. */
    public void insert(ServiceRequest request) {
        if (size == capacity) {
            resize();
        }
        heap[size] = request;
        siftUp(size);
        size++;
    }

    /** Extracts (removes) the highest-priority com.travelflow.service request. */
    public ServiceRequest extractMax() {
        if (size == 0) return null;
        ServiceRequest max = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        if (size > 0) siftDown(0);
        return max;
    }

    /** Peeks at the highest-priority com.travelflow.service request. */
    public ServiceRequest peek() {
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
            if (heap[idx].getPriority() > heap[parent].getPriority()) {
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
            int largest = idx;
            if (left < size && heap[left].getPriority() > heap[largest].getPriority()) {
                largest = left;
            }
            if (right < size && heap[right].getPriority() > heap[largest].getPriority()) {
                largest = right;
            }
            if (largest != idx) {
                swap(idx, largest);
                idx = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        ServiceRequest tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    private void resize() {
        int newCap = capacity * 2;
        ServiceRequest[] newHeap = new ServiceRequest[newCap];
        System.arraycopy(heap, 0, newHeap, 0, capacity);
        heap = newHeap;
        capacity = newCap;
    }
}