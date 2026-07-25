import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AddTest {

    @Test
    void test()
    {
        JunitFrameworkImple obj=new JunitFrameworkImple();
        int result=obj.add(10,20);
        assertEquals(30, result);
    }
    @Test
    void test2()
    {
        JunitFrameworkImple obj=new JunitFrameworkImple();
        int result=obj.sub(10,20);
        assertEquals(-10, result);
    }
    @Test
    void test3()
    {
        JunitFrameworkImple obj=new JunitFrameworkImple();
        int result=obj.mul(10,20);
        assertEquals(200, result);
    }
}