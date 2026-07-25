package KrishnaSIR;

public class Circular_Linked_List {
    // Move Node class INSIDE
    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Move head INSIDE class
    Node head;

    // ALL methods INSIDE class
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Node curr = head;
            while (curr.next != head) {
                curr = curr.next;
            }
            newNode.next = head;
            head = newNode;
            curr.next = newNode;
        }
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Node curr = head;
            while (curr.next != head) {
                curr = curr.next;
            }
            curr.next = newNode;
            newNode.next = head;
        }
    }

    public void addPos(int data, int pos) {
        if (pos < 0) {
            System.out.println("Invalid Position");
            return;
        }
        if (pos == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node curr = head;
        for (int i = 1; i < pos - 1; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }
        head = head.next;
        curr.next = head;
    }

    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node curr = head;
        while (curr.next.next != head) {
            curr = curr.next;
        }
        curr.next = head;
    }

    public int size() {
        if (head == null) return 0;
        int count = 0;
        Node curr = head;
        do {  // FIXED: use do-while for single node
            count++;
            curr = curr.next;
        } while (curr != head);
        return count;
    }

    public boolean search(int key) {
        if (head == null) return false;
        Node curr = head;
        do {  // FIXED: use do-while
            if (curr.data == key) return true;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node curr = head;
        do {  // FIXED: use do-while
            System.out.println(curr.data);
            curr = curr.next;
        } while (curr != head);
    }

    // main method INSIDE class
    public static void main(String[] args) {
        Circular_Linked_List list = new Circular_Linked_List();

        list.addFirst(30);
        list.addLast(40);
        list.addFirst(20);
        list.display();  // 20 30 40

        list.addPos(25, 1);
        list.display();  // 20 25 30 40

        System.out.println("Size: " + list.size());      // 4
        System.out.println("Search 25: " + list.search(25));  // true
        System.out.println("Search 99: " + list.search(99));  // false

        list.deleteFirst();
        list.display();  // 25 30 40
        list.deleteLast();
        list.display();  // 25 30
    }
}
