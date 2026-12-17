package agh.po.symulator;
import java.util.ArrayList;
import java.util.List;


public class Samochod extends Thread {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja aktualnaPozycja;
    private volatile Pozycja cel;

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    public Samochod() {
        this.aktualnaPozycja = new Pozycja();
    }

    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.aktualnaPozycja = aktualnaPozycja != null ? aktualnaPozycja : new Pozycja();
        setDaemon(true);
        start();
    }

    public void wlacz() {
        stanWlaczenia = true;
        if (silnik != null) {
            silnik.uruchom();
        }
        notifyListeners();
    }

    public void wylacz() {
        stanWlaczenia = false;
        if (silnik != null) {
            silnik.zatrzymaj();
        }
        if (skrzynia != null) {
            skrzynia.zerujBieg();
        }
        notifyListeners();
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public boolean isWlaczony() { return stanWlaczenia; }
    public String getNrRejest() { return nrRejest; }
    public String getModel() { return model; }
    public double getPredkoscMax() { return predkoscMax; }
    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegow getSkrzynia() { return skrzynia; }
    public Sprzeglo getSprzeglo() { return sprzeglo; }

    @Override
    public String toString() { return model + " " + nrRejest; }
    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }
    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        sprzeglo.zwolnij();
        notifyListeners();
    }
    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                aktualnaPozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
    public double getPredkosc() {
        if (!stanWlaczenia || silnik == null || skrzynia == null || sprzeglo == null) {
            return 0;
        }
        if (sprzeglo.isStanSprzegla()) {
            return 0;
        }
        double predkosc = silnik.getObroty() * skrzynia.getAktPrzelozenie() * 0.01;
        return Math.min(predkosc, predkoscMax);
    }
}

