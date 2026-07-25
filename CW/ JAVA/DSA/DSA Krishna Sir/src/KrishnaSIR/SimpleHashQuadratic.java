package KrishnaSIR;

public class SimpleHashQuadratic
{
    private int[] table = new int[10] ;
    private int size = 10 ;

    SimpleHashQuadratic()
    {
        for(int i = 0 ; i < size ; i++)
        {
            table[i] = -1;
        }
    }

    int hash(int key)
    {
        return key % size ;
    }

    //insert operation
    void insert(int key)
    {
        int h = hash(key) ;
        int j = 0 ;
        int i = h ;
        while(table[i] != -1 && table[i] != key )
        {
            j = j + 1 ;
            i = ( h + j*j ) % size ;
        }
        table[i] = key ;
    }

    boolean search(int key)
    {
        int h = hash(key) ;
        int j = 0 ;
        int i = h ;

        while(table[i] != -1)
        {
            if(table[i] == key)
            {
                return true ;
            }
            j++ ;
            i = ( h + j*j ) % size ;
        }
        return false ;
    }

    //deletion operation
    void delete (int key)
    {
        int h = hash(key) ;
        int j = 0 ;
        int i = h ;

        while(table[i] != -1)
        {
            if(table[i] == key)
            {
                table[i] = -1 ;
                return ;
            }
            j++ ;
            i = ( h + j*j ) % size ;
        }
    }

    void show()
    {
        for(int x : table)
        {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        SimpleHashQuadratic shq = new SimpleHashQuadratic() ;
        shq.show();
        shq.insert(21);
        shq.insert(31);
        shq.insert(41);
        shq.insert(51);
        shq.insert(61);
        shq.show();
        System.out.println("search 51"+shq.search(51));
        shq.delete(51);
        shq.show();
    }
}
