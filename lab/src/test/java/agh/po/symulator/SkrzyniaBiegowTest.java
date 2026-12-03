package agh.po.symulator;
import org.junit.Test;
import static org.junit.Assert.*;
public class SkrzyniaBiegowTest {
    @Test
    public void testZmianaBieguZeSprzeglem() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Sport");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "8HP", 5, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiększBieg();
        assertEquals(1, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktBieg());
    }

    @Test
    public void testZakresBiegow() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Sport");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "8HP", 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiększBieg();
        skrzynia.zwiększBieg();
        skrzynia.zwiększBieg();
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktBieg());
    }

    @Test(expected = Exception.class)
    public void testWyjatekBezSprzegla() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Sport");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "8HP", 5, sprzeglo);

        skrzynia.zwiększBieg();
    }
}
