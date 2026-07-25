package KrishnaSIR;

public class QueueImpl {
    int queue[] = new int[5];
    int front ;
    int rear = -1 ;
    int size = 0 ;

    public void enqueue(int data)
    {
        rear = rear + 1 ;
        queue[rear] = data ;
        size = size + 1;
    }

    public int dequeue()
    {
        int data = queue[front];
        front = front + 1;
        size = size - 1 ;
        return data ;
    }

    public void show()
    {
        System.out.println("Element of Queue are : ");
        for(int i = 0 ; i < size ; i++)
        {
            System.out.println(queue[front+i]);
        }
    }

    public static void main(String[] args)
    {
        QueueImpl q = new QueueImpl();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.dequeue();
        q.show();
    }
}
