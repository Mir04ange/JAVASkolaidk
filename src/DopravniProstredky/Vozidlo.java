package DopravniProstredky;

public class Vozidlo {
    private double znacka;
    private double spotreba;

    public Vozidlo(double znacka, double spotreba) {
        this.znacka = znacka;
        this.spotreba = spotreba;
    }

    public double getZnacka() {
        return znacka;
    }

    public void setZnacka(double znacka) {
        this.znacka = znacka;
    }

    public double getSpotreba() {
        return spotreba;
    }

    public void setSpotreba(double spotreba) {
        this.spotreba = spotreba;
    }
}
