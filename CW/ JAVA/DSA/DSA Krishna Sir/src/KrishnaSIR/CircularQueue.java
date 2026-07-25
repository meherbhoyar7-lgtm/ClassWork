package KrishnaSIR;

public class CircularQueue {
    int queue[] = new int[5];
    int front ;
    int rear = -1 ;
    int size = 0 ;

    public void enqueue(int data)
    {
        if(! isFull())
        {
            rear = ( rear + 1 ) % 5 ;
            queue[rear] = data ;
            size = size + 1 ;
        }
        else
        {
            System.out.println("Insertion is not possible");
        }
    }

    public int dequeue()
    {
        int data = queue[front] ;
        if( ! isEmpty())
        {
            front = ( front + 1 ) % 5 ;
            size = size - 1 ;
        }
        else
        {
            System.out.println("Deletions is not possible");
        }
        return data ;
    }

    public void show()
    {
        System.out.println("Element of Queue are :");

        for(int i = 0 ; i < size ; i++)
        {
            System.out.println(queue[(front + i) % 5]);
        }
        System.out.println();
        for(int n : queue)
        {
            System.out.println(n + "\t");
        }
    }

    public int getSize()
    {
        return size ;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public boolean isFull()
    {
        return size == 5 ;
    }

    public static void main(String[] args)
    {
        CircularQueue q = new CircularQueue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.dequeue();

        q.show() ;
        System.out.println();
        System.out.println("Size is " +q.getSize());
    }
}
