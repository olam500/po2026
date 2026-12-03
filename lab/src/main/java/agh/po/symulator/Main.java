package agh.po.symulator;

public class Main {
    public static void main(String[] args) throws Exception {
        Silnik silnik = new Silnik("BMW", "B58", 7000);
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Sport");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "8HP", 6, sprzeglo);
        Pozycja start = new Pozycja(0, 0);

        Samochod auto = new Samochod("KR 12345", "Seria 3", 250.0, silnik, skrzynia, sprzeglo, start);

        auto.wlacz();
        System.out.println("Obroty po włączeniu: " + silnik.getObroty());
        sprzeglo.wcisnij();
        skrzynia.zwiększBieg();
        sprzeglo.zwolnij();
        System.out.println("Aktualny bieg: " + skrzynia.getAktBieg());

        auto.wylacz();
        System.out.println("Obroty po wyłączeniu: " + silnik.getObroty());
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3,4);
        while(p.getX() != cel.getX() || p.getY() != cel.getY()){
            p.przemiesc(0.1, 10, cel);
            p.wyswietlPozycje();
        }
    }
}
