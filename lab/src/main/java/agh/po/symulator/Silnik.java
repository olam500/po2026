package agh.po.symulator;
public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }
    public void uruchom() {

        this.obroty = 800;
    }
    public void zatrzymaj() {
        this.obroty = 0;
    }
    public void zwiekszObroty() {
        if (obroty > 0 && obroty + 100 <= maxObroty) {
            obroty += 100;
        }
    }
    public void zmniejszObroty() {
        if (obroty - 100 >= 800) {
            obroty -= 100;
        }
    }
    public int getObroty() {

        return obroty;
    }
    public int getMaxObroty() {

        return maxObroty;
    }
}
