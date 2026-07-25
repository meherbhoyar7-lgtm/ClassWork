package KrishnaSIR;

public class SimpleHashChaining {
    private static Node[] table = new Node[10];

    class Node
    {
        int key;
        Node next;

        Node(int key)
        {
            this.key = key;
            this.next = null;
        }
    }

    int hash(int key)
    {
        return (key % 10);
    }

    //insert
    void insert(int key)
    {
        int i = hash(key);
        Node newNode = new Node(key);
        newNode.next = table[i];
        table[i] = newNode;
    }

    //searching
    boolean search(int key)
    {
        int i = hash(key);
        Node curr = table[i];
        while (curr != null)
        {
            if (curr.key == key)
            {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    //deletion
    void delete(int key)
    {
        int i = hash(key);
        Node curr = table[i];
        Node prev = null;
        while (curr != null && curr.key != key)
        {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null)
            return;
        if (prev == null)
        {
            table[i] = curr.next;
        } else
        {
            prev.next = curr.next;
        }
    }

    void show()
    {
        for (int i = 0; i < 10; i++)
        {
            System.out.print(i + ":");
            Node curr = table[i];
            while (curr != null)
            {
                System.out.print(curr.key + "->");
                curr = curr.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args)
    {
        SimpleHashChaining h = new SimpleHashChaining();

        h.insert(21);
        h.insert(11);
        h.insert(51);
        System.out.println("Search" + h.search(21));
        h.show();
        h.delete(11);
    }
}