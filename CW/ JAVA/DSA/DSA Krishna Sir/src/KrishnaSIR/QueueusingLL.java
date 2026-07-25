package KrishnaSIR;

class QueueusingLL
{
    private class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    private Node front;
    private Node rear;
    private int size;

    public QueueusingLL()
    {
        this.front=null;
        this.rear=null;
        this.size=0;
    }

    //1. enqueue operation to insert
    public void enqueue(int item)
    {
        Node newNode=new Node(item);

        if(isEmpty())
        {
            front=rear=newNode;
        }
        else
        {
            rear.next=newNode;
            rear=newNode;
        }
        size++ ;
        System.out.println("the item enqueue is"+item);
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("canot perform del operafor ");
        }

        int data=front.data;
        front=front.next;
        size--;
        System.out.print("deque ele is"+data);
        return data;
    }
    public boolean isEmpty()
    {
        return front == null ;
    }
    public int size()
    {
        return size;
    }
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queus is empty");
            return;
        }

        Node curr=front;
        while(curr != null)
        {
            System.out.println(curr.data +"->");
            curr = curr.next;
        }
    }
    public static void main(String args[])
    {
        QueueusingLL qll=new QueueusingLL();

        qll.enqueue(10);
        qll.enqueue(20);
        qll.enqueue(30);
        qll.enqueue(40);
        System.out.println("size is"+qll.size());
        qll.dequeue();
        System.out.println("size is"+qll.size());
    }
}
