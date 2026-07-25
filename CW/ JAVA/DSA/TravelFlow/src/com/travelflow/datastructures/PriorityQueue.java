package com.travelflow.datastructures;

import com.travelflow.model.ServiceRequest;

/**
 * Priority queue built on top of MaxHeap for com.travelflow.service requests.
 *
 * DSA: Heaps & Priority Queues (M5 – CO5)
 */
public class PriorityQueue {

    private MaxHeap maxHeap;

    public PriorityQueue(int capacity) {
        this.maxHeap = new MaxHeap(capacity);
    }

    /** Enqueues a com.travelflow.service request with its embedded priority. */
    public void enqueue(ServiceRequest request) {
        maxHeap.insert(request);
    }

    /** Dequeues the highest-priority com.travelflow.service request. */
    public ServiceRequest dequeue() {
        return maxHeap.extractMax();
    }

    /** Peeks at the highest-priority com.travelflow.service request. */
    public ServiceRequest peek() {
        return maxHeap.peek();
    }

    /** Checks if priority queue is empty. */
    public boolean isEmpty() {
        return maxHeap.isEmpty();
    }

    /** Returns current size. */
    public int size() {
        return maxHeap.size();
    }
}