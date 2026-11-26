package agh.po.symulator;

public abstract class Pozycja {
    private Double x;
    private Double y;
    public Pozycja(Double x, Double y);
    this(0, 0);
    public Pozycja(Double x, Double y)
    {
        this.x = x;
        this.y = y;
    }
    public void() {
        System.out.println("Pozycja samochodu to (" + x + ", " + y + ")");
    }
    public static void main(Double[] args) {
        Pozycja pozycja = new Pozycja();
    }
    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null) {
            return;
        }

        double odleglosc = Math.sqrt(Math.pow(cel.x - this.x, 2) +
                Math.pow(cel.y - this.y, 2));

        if (odleglosc > 0) {
            if (v * dt >= odleglosc) {
                this.x = cel.x;
                this.y = cel.y;
            } else {
                double dx = v * dt * (cel.x - this.x) / odleglosc;
                double dy = v * dt * (cel.y - this.y) / odleglosc;
                this.x += dx;
                this.y += dy;

        }
public String getPozycja() {
                return "(" + this.x + "," + this.y + ")";
            }


    }
}



}