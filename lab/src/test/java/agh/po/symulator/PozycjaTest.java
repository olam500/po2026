package agh.po.symulator;
import org.junit.Test;
import static org.junit.Assert.*;
public class PozycjaTest {
    @Test
    public void testPrzemiescJedenKrok() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(0.1, 10, cel);

        assertEquals(0.6, p.getX(), 0.0001);
        assertEquals(0.8, p.getY(), 0.0001);
    }
    @Test
    public void testNiePrzeskakujeCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(10.0, 50, cel);

        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
    }
    @Test
    public void testStoiWCelu() {
        Pozycja p = new Pozycja(3, 4);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(0.1, 10, cel);

        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
    }
}
