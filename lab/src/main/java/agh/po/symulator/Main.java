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

        auto.wcisnijSprzeglo();
        auto.zwiekszBieg();
        auto.zwolnijSprzeglo();
        System.out.println("Aktualny bieg: " + skrzynia.getAktBieg());

        auto.zwiekszObroty();
        auto.zwiekszObroty();

        auto.jedzDo(new Pozycja(100, 100));

        for (int i = 0; i < 20; i++) {
            System.out.println("t=" + (i * 100) + "ms -> " + auto.getAktPozycja().getPozycja());
            Thread.sleep(100);
        }

        auto.wylacz();
        System.out.println("Obroty po wyłączeniu: " + silnik.getObroty());
    }
}