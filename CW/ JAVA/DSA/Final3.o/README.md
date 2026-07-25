# 🚀 TravelFlow - Smart Travel Booking & Reservation System

## Project Overview

TravelFlow is a comprehensive backend system that simulates a large-scale travel booking platform integrating **flights, trains, and buses**. The system demonstrates integrated applications of key Data Structures and Algorithms concepts in a real-world scenario.

---

## 📊 DSA Concepts Integration

### 1. **Arrays (M3 - CO3)**
**Use Case:** Fixed seat layouts in flights/trains
- **Location:** `Route.java`, `Seat[]` array
- **Complexity:** O(1) random access for seat booking
- **Implementation:**
  ```java
  Seat[] seats; // Fixed-size array for seat management
  public Seat getSeat(int index) { // O(1)
      return seats[index];
  }
  ```

---

### 2. **Linked Lists (M3 - CO3)**

#### A. **BookingLinkedList (Doubly Linked)**
**Use Case:** Maintain chronological booking records with bidirectional traversal
- **Location:** `BookingLinkedList.java`
- **Operations:**
  - Add booking: O(1)
  - Remove booking: O(n)
  - Forward/Reverse traversal: O(n)
- **Key Features:**
  - Doubly-linked structure for reverse-order display
  - User-specific booking retrieval

```java
public class BookingLinkedList {
    class Node {
        Booking data;
        Node prev, next;
    }
    public void add(Booking b); // O(1)
    public Booking remove(String id); // O(n)
    public void displayReverse(); // O(n)
}
```

#### B. **WaitlistLinkedList (Singly Linked)**
**Use Case:** FIFO waitlist for fully booked routes
- **Location:** `WaitlistLinkedList.java`
- **Operations:**
  - Enqueue (add): O(1)
  - Dequeue (remove): O(1)
  - FIFO passenger management
  
```java
public class WaitlistLinkedList {
    class Node {
        String userId;
        String passengerName;
        Node next;
    }
    public void add(String userId, String name); // O(1)
    public String remove(); // O(1) - FIFO
}
```

---

### 3. **Stacks (M4 - CO4)**
**Use Case:** Undo last booking operations, navigation history
- **Location:** `Stack.java`
- **Operations:**
  - Push: O(1)
  - Pop: O(1)
  - Peek: O(1)

```java
public class Stack<T> {
    private Node<T> top;
    public void push(T data); // O(1)
    public T pop(); // O(1)
    public T peek(); // O(1)
}
```

**Application in BookingService:**
```java
private Stack<String> undoStack; // Track booking IDs
public void undoLastBooking() {
    String bookingId = undoStack.pop(); // O(1)
    cancelBooking(bookingId);
}
```

---

### 4. **Circular Queues (M4 - CO4)**
**Use Case:** Time-slotted refund processing in batches
- **Location:** `CircularRefundQueue.java`
- **Operations:**
  - Enqueue: O(1)
  - Dequeue: O(1)
  - Batch processing: O(n)

```java
public class CircularRefundQueue {
    private Booking[] queue;
    private int front, rear, size, capacity;
    
    public boolean enqueue(Booking booking); // O(1)
    public Booking dequeue(); // O(1)
    public void processBatch(); // O(n)
}
```

**Key Features:**
- Fixed-size circular buffer
- Wraparound indexing using modulo operator
- Automatic resizing on capacity overflow

---

### 5. **Heaps & Priority Queues (M5 - CO5)**

#### MinHeap Implementation
**Use Case:** Top-K queries for cheapest/fastest travel options
- **Location:** `MinHeap.java`
- **Operations:**
  - Insert: O(log n)
  - Extract Min: O(log n)
  - Get Top-K: O(k log n)

```java
public class MinHeap<T extends Comparable<T>> {
    private List<T> heap;
    
    public void insert(T value); // O(log n)
    public T extractMin(); // O(log n)
    public List<T> getTopK(int k); // O(k log n)
}
```

**Application:**
```java
// Find 5 cheapest routes
public void showCheapestRoutes(int k) {
    List<RouteWrapper> cheapest = priceHeap.getTopK(k); // O(k log n)
    // Display results
}
```

---

### 6. **Hash Maps (M6 - CO6)**

#### A. **RouteHashMap**
**Use Case:** O(1) average lookup for routes by ID
- **Location:** `RouteHashMap.java`
- **Operations:**
  - Put: O(1) average, O(n) worst case
  - Get: O(1) average
  - Remove: O(1) average

```java
public class RouteHashMap {
    private Entry[] table;
    private int size;
    
    public void put(String key, Route value); // O(1) avg
    public Route get(String key); // O(1) avg
    public List<Route> getAllRoutes(); // O(n)
}
```

#### B. **Java HashMap for Booking & Refund Tracking**
**Use Case:** Lightning-fast refund status lookup
- **Location:** `RefundService.java`, `UserService.java`
- **Operations:** O(1) average lookup

```java
private Map<String, RefundRequest> refundMap; // O(1) lookup
private Map<String, User> userMap; // O(1) user lookup
```

---

### 7. **Algorithms & Optimization**

#### A. **Time Complexity Analysis**

| Operation | Algorithm | Complexity |
|-----------|-----------|-----------|
| Book Seat | Array access | O(1) |
| Find Route | Hash Map lookup | O(1) avg |
| Search by Source-Dest | Linear scan | O(n) |
| Find Cheapest | Heap extraction | O(k log n) |
| Cancel Booking | Array + LL removal | O(n) |
| Process Refunds | Batch queue cycle | O(n) |
| Undo Booking | Stack pop | O(1) |

#### B. **Binary Search Optimization**
For large datasets, route search can be optimized:
```java
// Currently O(n) linear search
// Can be O(log n) with sorted structure + binary search
public void searchByPriceRange(int minPrice, int maxPrice) {
    // Linear scan implementation
    // Could use binary search if routes sorted by price
}
```

---

## 🏗️ Project Structure

```
com/travelflow/
├── Main.java                           # Main application entry
├── models/
│   ├── User.java                       # User profile
│   ├── Route.java                      # Route/Journey definition
│   ├── Seat.java                       # Individual seat
│   ├── Booking.java                    # Booking record
│   ├── RefundRequest.java              # Refund tracking
│   └── WaitlistEntry.java              # Waitlist entry
├── services/
│   ├── RouteService.java               # Route management (Hash Map + Heap)
│   ├── BookingService.java             # Booking with LL + Stack + Queue
│   ├── RefundService.java              # Refund processing (Circular Queue)
│   └── UserService.java                # User management (Hash Map)
├── datastructures/
│   ├── Stack.java                      # Generic stack implementation
│   ├── CircularRefundQueue.java        # Circular queue for refunds
│   ├── WaitlistLinkedList.java         # Singly linked list
│   ├── BookingLinkedList.java          # Doubly linked list
│   ├── MinHeap.java                    # Priority queue
│   └── RouteHashMap.java               # Custom hash map
└── data/
    └── RouteData.java                  # Initial route data loader
```

---

## 🎯 Key Features

### 1. **User Management**
- User registration with hash map storage
- O(1) user lookup and validation

### 2. **Route Management**
- Multi-modal transportation (Flights, Trains, Buses)
- Hash map-based route indexing for fast lookups
- Min-heap for Top-K cheapest routes
- Price range filtering

### 3. **Booking System**
- Real-time seat availability checking
- Booking history via doubly-linked list
- Undo operations via stack
- Automatic waitlist management for fully-booked routes

### 4. **Waitlist Management**
- FIFO queue-based passenger waiting list
- Automatic seat offer when cancellation occurs
- Per-route waitlist tracking

### 5. **Refund Processing**
- Circular queue for batch refund processing
- Time-slotted processing capability
- Hash map for refund status tracking
- Automatic seat release upon cancellation

### 6. **System Statistics**
- Real-time booking metrics
- Hash map collision ratio
- Capacity monitoring
- Pending operations tracking

---

## 📋 Usage Guide

### Running the Application
```bash
javac -d bin src/com/travelflow/**/*.java
java -cp bin com.travelflow.Main
```

### Main Menu Navigation
```
1. User Management
   - Register new users
   - View all users

2. Route Management
   - View all routes
   - Search routes (Source → Destination)
   - Find cheapest routes (Top-K using Heap)
   - Search by price range (Binary search applicable)

3. Booking Management
   - Book tickets
   - View bookings (forward/reverse via doubly-linked list)
   - View user-specific bookings
   - Cancel bookings (with automatic refund)
   - Undo operations (Stack)
   - View waitlists (Singly-linked list)

4. Refund Processing
   - View pending refunds (Circular queue)
   - Process single/batch refunds
   - Track refund status (Hash map)

5. System Statistics
   - Overall metrics
   - DSA performance indicators
```

---

## 🔬 DSA Complexity Analysis

### Space Complexity
- **Routes:** O(n) - where n = number of routes
- **Bookings:** O(b) - where b = number of bookings
- **Waitlists:** O(w) - where w = total waitlisted passengers
- **Hash Maps:** O(n) average, O(n²) worst case

### Time Complexity Summary
```
Operation                 | Time Complexity | DSA Used
--------------------------|-----------------|------------------
Register User             | O(1)            | Hash Map
Book Seat                 | O(1)            | Array + Hash Map
Find Route                | O(1) avg        | Hash Map
Search Routes             | O(n)            | Linear Search
Find Cheapest (Top-K)     | O(k log n)      | Min Heap
Cancel Booking            | O(n)            | Array + LL traversal
Undo Booking              | O(1)            | Stack
Add to Waitlist           | O(1)            | Singly-LL + O(1) hash map
Process Batch Refunds     | O(n)            | Circular Queue
Get User Bookings         | O(n)            | LL traversal + filtering
--------------------------|-----------------|------------------
```

---

## 💡 Learning Outcomes

This project demonstrates:

✅ **Practical DSA Applications** - Real-world problem solving using multiple data structures
✅ **Time-Space Tradeoffs** - When to use which data structure
✅ **Algorithm Optimization** - O(1) vs O(n) vs O(log n) operations
✅ **System Design** - Integrating multiple DSAs into cohesive system
✅ **Performance Monitoring** - Hash map statistics, collision rates
✅ **Scalability** - How system performs as data grows
✅ **Object-Oriented Design** - Encapsulation, service layer architecture

---

## 🚀 Future Enhancements

1. **Persistent Storage** - Database integration for data persistence
2. **Concurrency** - Thread-safe operations for multi-user environment
3. **Advanced Algorithms** - Graph algorithms for route optimization
4. **Caching** - LRU cache for frequently accessed routes
5. **Payment Integration** - Secure transaction processing
6. **Machine Learning** - Demand prediction, dynamic pricing
7. **Real-time Updates** - WebSocket integration for live seat updates

---

## 📚 References

- **Complexity Analysis:** Big-O Notation standard
- **Data Structures:** Classic algorithms textbook implementations
- **Design Patterns:** Service layer, Repository pattern
- **Best Practices:** SOLID principles, Clean Code

---

**Created for:** DSA Project (Data Structures & Algorithms)
**Language:** Java
**Version:** 1.0
