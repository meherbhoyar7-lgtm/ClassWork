package KrishnaSIR;

public class SingleLinkedListFInal {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    //head pointer
    private Node head;

    //Insertion operations

    //1. insert at starting position
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head; // link new node to curremt head
        head = newNode;
    }


    //2. insert at end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null)
            head = newNode;

        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    //3 insert at desired position(0 based index)

    //position =0 addFirst
    public void addAtPos(int data, int pos) {
        if (pos < 0)
            System.out.println("invalid position");

        if (pos == 0) {
            addFirst(data);
        }
        Node curr = head;

        for (int i = 0; i < pos - 1; i++) {
            curr = curr.next;

        }
        Node newNode = new Node(data);
        newNode.next = curr.next;
        curr.next = newNode;
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        } else if (head.next == null) {
            head = null;
            return;
        } else if (head.next != null) {
            Node curr = head;
            head = head.next;
            curr.next = null;
        }
    }

    public void deleteLast() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        } else if (head.next == null) {
            head = null;
            return;
        }
        Node curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }
        curr.next = null;
    }

    public int size()
    {
        int count = 0;
        Node curr = head ;

        while( curr != null )
        {
            count++;
            curr = curr.next ;
        }
        return count ;
    }

    public boolean search ( int key )
    {
        Node curr = head ;
        while( curr!= null )
        {
            if( curr.data == key )
            {
                return true ;
            }
            curr = curr.next ;
        }
        return false ;
    }

    public void DeleteByValue (int key)
    {
        if (head == null)
        {
            System.out.println("list is empty");
            return ;
        }
        if(head.data == key)
        {
            head = head.next;
            return ;
        }
        Node curr = head ;
        while(curr.next != null)
        {
            if(curr.next.data == key)
            {
                curr.next = curr.next.next;
                return ;
            }
            curr = curr.next;
        }
        System.out.println("Value not found in the list.");;
    }

    public void display() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data + "");
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        SingleLinkedListFInal list = new SingleLinkedListFInal() ;
        list.addFirst(10);
        list.addFirst(5);
        list.addFirst(3);

        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        list.addAtPos(25, 4);
        list.addAtPos(35, 6);

        list.display();
        list.deleteFirst();
        list.deleteLast();
        list.display();

        System.out.println("Total Node in the LL are " +list.size());
        System.out.println(list.search(30));
        list.DeleteByValue(25);
        list.display();
    }
}

