package lab9test;

import static org.junit.Assert.*;
import org.junit.Test;

import lab9.Main;

public class MainTest {

    @Test
    public void testIsEvenZero() throws Exception {
    	assertFalse(Main.isEven(0));
        assertTrue(Main.isOdd(0));
    }

    @Test
    public void testIsEvenNegativeOne() throws Exception {
        assertFalse(Main.isEven(-1));
        assertTrue(Main.isOdd(-1));
    }

    @Test(expected=Exception.class)
    public void testIsEvenMaxValue() throws Exception {
        Main.isEven(Integer.MAX_VALUE);
    }
}
