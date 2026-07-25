package KrishnaSIR;

public class DoubleEndedQueue {
    private int[] dq = new int[4];
    private int front = 0 ; int rear = - 1 ;

    public void InsertBeggining(int value)
    {
        if (front == 0 && rear == 3) {
            System.out.println("Dequeue is Full");
        }
        if (front == 0) {
            System.out.println("Insert at beggining is not possible");
        } else {
            front = front - 1;
            dq[front] = value;
        }
    }

    public void InsertEnding(int value)
    {
        if( front == 0 && rear == 3)
        {
            System.out.println("Dequeue is Full");
        }
        if ( rear == 3)
        {
            System.out.println("Insertion at Ending");
        }
        else
        {
            rear = rear + 1 ;
            dq[rear] = value ;
        }
    }

    public void DeleteBeggining(int value)
    {
        if( front == -1 )
        {
            System.out.println("Deletion is not possible");
        }
        else
        {
            dq[front] = value ;
            if( front == rear )
            {
                front = -1 ;
                rear = -1 ;
            }
            else
            {
                front = front + 1 ;
            }
        }
    }

    public void DeleteEnding( int value )
    {
        if (front == -1) {
            System.out.println("Deletion is not possible");
        } else {
            value = dq[rear];
            if (front == rear) {
                rear = -1;
                front = -1;
            } else
            {
                rear = rear - 1 ;
            }
        }
    }

    public static void main(String[] args)
    {
        DoubleEndedQueue hathi = new DoubleEndedQueue() ;
        hathi.InsertBeggining(100);
        hathi.InsertEnding(120);
    }
}
