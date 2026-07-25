package KrishnaSIR;

public class StackUsingLinkedList
{
    private class Node
    {
        int data ;
        Node next ;

        Node(int data)
        {
            this.data = data ;
            this.next = null ;
        }
    }

    private Node top ;
    private int size ;

    StackUsingLinkedList()
    {
        this.top = null ;
        this.size = 0 ;
    }

    //Push an element to LL.

    public void push ( int item )
    {
        Node newNode = new Node(item) ;
        newNode.next = top ;
        top = newNode ;

        size = size + 1 ;
        System.out.println("Pushed item is "+item);
    }

    //pop method to remove element from stack

    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
        }
        int data = top.data ;
        top = top.next;
        size-- ;
        System.out.println("poped value is " +data);
        return data ;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Is Empty");
        }
        return top.data ;
    }

    public int size()
    {
        return size ;
    }

    public boolean isEmpty()
    {
        return top == null ;
    }

    public static void main(String[] args)
    {
        StackUsingLinkedList sll = new StackUsingLinkedList() ;
        System.out.println("Is stack empty :" +sll.isEmpty());

        sll.push(10);
        sll.peek();
        sll.push(20);
        sll.push(30);
        sll.peek();
        System.out.println("Size is st ll is " +sll.size());
        sll.pop();
        System.out.println("Size of st ll is "+sll.size());
    }
}