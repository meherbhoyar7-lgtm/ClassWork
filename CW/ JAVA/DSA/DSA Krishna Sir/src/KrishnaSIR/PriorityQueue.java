package KrishnaSIR;

public class PriorityQueue
{

    static class Node
    {
        int data, priority;
        Node next;

        Node(int d, int p)
        {
            data = d;
            priority = p;
        }
    }

    static class PriorityQueueLL
    {
        Node head;

        void enqueue(int data, int priority)
        {
            Node newNode = new Node(data, priority);

            if (head == null || head.priority > priority)
            {
                newNode.next = head;
                head = newNode;
                return;
            }

            Node curr = head;
            while (curr.next != null && curr.next.priority <= priority)
            {
                curr = curr.next;
            }

            newNode.next = curr.next;
            curr.next = newNode;
        }

        int dequeue()
        {
            if (head == null) return -1;
            int val = head.data;
            head = head.next;
            return val;
        }

        int peek() {
            return head != null ? head.data : -1;
        }

        boolean isEmpty() {
            return head == null;
        }

        void display()
        {
            Node temp = head;
            while (temp != null)
            {
                System.out.print(temp.data + "(" + temp.priority + ") ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        PriorityQueueLL pq = new PriorityQueueLL();
        pq.enqueue(10, 2);
        pq.enqueue(20, 1);
        pq.enqueue(30, 0);
        pq.enqueue(40, 3);

        pq.display();

        System.out.println(pq.dequeue());
        System.out.println(pq.dequeue());

        pq.display();
    }
}