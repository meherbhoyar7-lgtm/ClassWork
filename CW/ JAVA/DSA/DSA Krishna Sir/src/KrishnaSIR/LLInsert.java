package KrishnaSIR;

class Node1 {  // Keep your Node1 name
    int data;
    Node1 next;  // Changed to Node1
    Node1(int data) {
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList {
    void display(Node1 head) {  // Changed to Node1
        Node1 curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    // FIX 1: Return new head (pass-by-value solution)
    Node1 addAtEnd(int e, Node1 head) {
        Node1 temp = new Node1(e);

        if (head == null) {
            return temp;  // Return new head
        } else {
            Node1 curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = temp;
            return head;  // Return unchanged head
        }
    }
}

public class LLInsert {
    public static void main(String[] args) {
        SingleLinkedList ll = new SingleLinkedList();
        Node1 p1 = new Node1(10);
        Node1 p2 = new Node1(20);
        Node1 p3 = new Node1(30);
        Node1 p4 = new Node1(40);
        Node1 p5 = new Node1(50);

        p1.next = p2;
        p2.next = p3;
        p3.next = p4;
        p4.next = p5;

        Node1 head = p1;

        // FIX 2: Update head with returned value
        head = ll.addAtEnd(60, head);
        head = ll.addAtEnd(70, head);
        head = ll.addAtEnd(80, head);

        ll.display(head);  // Now works: 10 20 30 40 50 60 70 80
    }
}
