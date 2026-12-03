package agh.po.symulator;
import org.junit.Test;
import static org.junit.Assert.*;
public class SilnikTest {
    @Test
    public void testUruchomIZatrzymaj() {
        Silnik s = new Silnik("BMW", "B58", 5000);
        s.uruchom();
        assertEquals(800, s.getObroty());

        s.zatrzymaj();
        assertEquals(0, s.getObroty());
    }

    @Test
    public void testZwiekszObrotyNiePrzekraczaMax() {
        Silnik s = new Silnik("BMW", "B58", 1000);
        s.uruchom();
        s.zwiekszObroty();
        s.zwiekszObroty();
        s.zwiekszObroty();

        assertEquals(1000, s.getObroty());
    }

    @Test
    public void testZmniejszObrotyNieSpadaPonizejJalowych() {
        Silnik s = new Silnik("BMW", "B58", 5000);
        s.uruchom();
        s.zmniejszObroty();

        assertEquals(800, s.getObroty());
    }
}
