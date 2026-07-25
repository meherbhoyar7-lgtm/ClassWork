package com.travelflow.datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Min Heap for Priority Queue Implementation
 * Used for cheapest/fastest travel options (Top-K queries)
 */
public class MinHeap<T extends Comparable<T>> {
    
    private List<T> heap;
    
    public MinHeap() {
        this.heap = new ArrayList<>();
    }
    
    /**
     * Insert element into heap - O(log n)
     */
    public void insert(T value) {
        heap.add(value);
        bubbleUp(heap.size() - 1);
    }
    
    /**
     * Remove and return minimum element - O(log n)
     */
    public T extractMin() {
        if (isEmpty()) {
            return null;
        }
        
        T min = heap.get(0);
        
        if (heap.size() == 1) {
            heap.remove(0);
        } else {
            heap.set(0, heap.get(heap.size() - 1));
            heap.remove(heap.size() - 1);
            bubbleDown(0);
        }
        
        return min;
    }
    
    /**
     * Get minimum element without removing - O(1)
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return heap.get(0);
    }
    
    /**
     * Get top K elements - O(k log n)
     */
    public List<T> getTopK(int k) {
        List<T> topK = new ArrayList<>();
        MinHeap<T> tempHeap = new MinHeap<>();
        
        for (T item : heap) {
            tempHeap.insert(item);
        }
        
        for (int i = 0; i < k && !tempHeap.isEmpty(); i++) {
            topK.add(tempHeap.extractMin());
        }
        
        return topK;
    }
    
    /**
     * Bubble up operation for maintaining heap property
     */
    private void bubbleUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }
    
    /**
     * Bubble down operation for maintaining heap property
     */
    private void bubbleDown(int index) {
        while (true) {
            int smallest = index;
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            
            if (leftChild < heap.size() && 
                heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
                smallest = leftChild;
            }
            
            if (rightChild < heap.size() && 
                heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
                smallest = rightChild;
            }
            
            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }
    
    /**
     * Swap two elements
     */
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    
    /**
     * Check if heap is empty
     */
    public boolean isEmpty() {
        return heap.size() == 0;
    }
    
    /**
     * Get heap size
     */
    public int size() {
        return heap.size();
    }
    
    /**
     * Display heap elements
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Heap is empty");
            return;
        }
        
        for (int i = 0; i < heap.size(); i++) {
            System.out.print(heap.get(i) + " ");
        }
        System.out.println();
    }
}
