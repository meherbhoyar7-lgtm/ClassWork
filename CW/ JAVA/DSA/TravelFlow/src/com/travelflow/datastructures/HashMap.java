package com.travelflow.datastructures;

/**
 * Generic hash map using separate chaining (linked list per bucket).
 *
 * DSA: Hashing & Collections (M6 – CO6)
 */
public class HashMap<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Entry<K, V>[] buckets;
    private int capacity;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public HashMap(int initialCapacity) {
        this.capacity = initialCapacity;
        this.buckets = new Entry[capacity];
        this.size = 0;
    }

    /** Returns the bucket index for a given key. */
    private int getBucketIndex(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    /** Puts a key-value pair into the map. Overwrites if key exists. */
    public void put(K key, V value) {
        int idx = getBucketIndex(key);
        Entry<K, V> current = buckets[idx];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value; // overwrite
                return;
            }
            current = current.next;
        }
        // Key not found – insert at head of chain
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[idx];
        buckets[idx] = newEntry;
        size++;

        // Resize if load factor exceeded
        if ((double) size / capacity > LOAD_FACTOR) {
            resize();
        }
    }

    /** Returns the value for the given key, or null if not found. */
    public V get(K key) {
        int idx = getBucketIndex(key);
        Entry<K, V> current = buckets[idx];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    /** Checks whether the map contains the given key. */
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /** Removes the entry for the given key. Returns the removed value, or null. */
    public V remove(K key) {
        int idx = getBucketIndex(key);
        Entry<K, V> current = buckets[idx];
        Entry<K, V> prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[idx] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    /** Returns the number of entries in the map. */
    public int size() {
        return size;
    }

    /** Checks if the map is empty. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Resizes the internal bucket array when load factor is exceeded. */
    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        Entry<K, V>[] newBuckets = new Entry[newCapacity];
        for (int i = 0; i < capacity; i++) {
            Entry<K, V> current = buckets[i];
            while (current != null) {
                Entry<K, V> next = current.next;
                int newIdx = Math.abs(current.key.hashCode()) % newCapacity;
                current.next = newBuckets[newIdx];
                newBuckets[newIdx] = current;
                current = next;
            }
        }
        buckets = newBuckets;
        capacity = newCapacity;
    }

    /** Displays all key-value pairs (for debugging). */
    public void display() {
        for (int i = 0; i < capacity; i++) {
            Entry<K, V> current = buckets[i];
            if (current != null) {
                System.out.print("  Bucket " + i + ": ");
                while (current != null) {
                    System.out.print("[" + current.key + "=" + current.value + "] ");
                    current = current.next;
                }
                System.out.println();
            }
        }
    }
}