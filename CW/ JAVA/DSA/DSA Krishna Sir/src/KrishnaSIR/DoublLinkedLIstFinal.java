package KrishnaSIR;

public class DoublLinkedLIstFinal
{
    static class Node
    {
        int data;
        Node next;
        Node prev;
        Node(int data)
        {
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    private Node head;
    private Node tail;
    public DoublLinkedLIstFinal()
    {
        head=null;
        tail=null;
    }

    //Insertion methods
    public void addFirst(int data)
    {
        Node newNode =new Node(data);
        if(head == null)
        {
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;

    }

    public void addLast(int data)
    {
        Node newNode=new Node(data);
        if(head == null)
        {
            head= tail= newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;

    }

    public void addAtPosition(int data,int pos)
    {
        if(pos < 0)
        {
            System.out.println("invalid position");
            return;
        }
        if(pos == 0)
        {
            addFirst(data);
            return;
        }
        if(pos == size())
        {
            addLast(data);
            return;
        }
        Node curr =head;
        for(int i=0;i<pos;i++)
        {
            curr=curr.next;
        }
        Node newNode=new Node(data);
        newNode.prev=curr.prev;
        newNode.next=curr;
        curr.prev.next=newNode;
        curr.prev=newNode;
    }
    public int size()
    {
        int count=0;
        Node curr=head;
        while(curr != null)
        {
            count++;
            curr=curr.next;

        }
        return count;
    }
    //deletion Operations
    public void deleteFirst()
    {
        if(head == null)
        {
            System.out.println("list is empty");
            return;
        }
        head=head.next;
        head.prev=null;
    }

    //delete at last
    public void deleteLast()
    {
        if(head ==  null)
        {
            System.out.println("list is empty");
            return;
        }
        if(head == tail)
        {
            head= tail=null;
            return;
        }
        tail=tail.prev;
        tail.next=null;
    }

    //searching of element
    public boolean search(int key)
    {
        Node curr =head;
        while(curr != null)
        {
            if(curr.data == key)
            {
                return true;
            }
            curr=curr.next;
        }
        return false;
    }

    //traversing
    public void displayForward()
    {
        Node curr=head;
        System.out.println("forward direction");
        while(curr != null)
        {
            System.out.println(curr.data+ "");
            curr=curr.next;

        }
        System.out.println();
    }

    //display reverse directions
    public void displayReverse()
    {
        Node curr=tail;
        System.out.println("reverse ");
        while(curr != null)
        {
            System.out.println(curr.data + "");
            curr=curr.prev;
        }
        System.out.println();
    }

    //get first element
    public int getFirst()
    {
        if(head == null)
        {
            System.out.println("list empty");
            return -1;
        }

        return head.data;
    }

    public int getLast()
    {
        if(tail  ==null && head == null)
        {
            System.out.println("list is empty");
            return -1;
        }

        return tail.data;
    }


    public static void main(String[] args)
    {
        DoublLinkedLIstFinal dll=new DoublLinkedLIstFinal();
        dll.addFirst(10);
        dll.addLast(20);
        dll.addLast(30);

        System.out.println(dll.getLast());
    }

}