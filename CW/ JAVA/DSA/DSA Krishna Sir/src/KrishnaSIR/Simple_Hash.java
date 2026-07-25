package KrishnaSIR;

public class Simple_Hash {
    private int[] table = new int[10];
    private int size = 10 ;

    Simple_Hash()
    {
        for(int i = 0 ; i < size ; i++)
        {
            table[i] = -1 ;
        }
    }

    int hash(int key)
    {
        return key % size ;
    }

    //create a insert method with Linear Probing
    void insert(int key)
    {
        int i = hash(key);
        while(table[i] != -1 && table[i] != key)
        {
            i = ( i + 1 ) % size ;
        }
        table[i] = key ;
    }

    //deletion
    void delete(int key)
    {
        int i = hash(key) ;
        while(table[i] != -1 )
        {
            if(table[i] == key )
            {
                table[i] = -1 ;
                return ;
            }
            i = (i+1) % size ;
        }
    }

    //searching
    boolean search(int key)
    {
        int i = hash(key) ;
        while(table[i] != -1)
        {
            if(table[i] == key)
                return true ;
            i = (i+1) % size ;
        }
        return false ;
    }

    //display
    void show() {
        for(int X : table)
            System.out.print(X + " ");
        System.out.println();
    }

    public static void main(String[] args)
    {
        Simple_Hash obj = new Simple_Hash();
        obj.show();
        obj.insert(21);
        obj.insert(33);
        obj.show();
        obj.insert(51);
        obj.show();
        obj.delete(51);
        obj.show();
        System.out.println("The element to be searched is " +obj.search(33));
    }
}