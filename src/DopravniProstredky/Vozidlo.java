package DopravniProstredky;

public class Vozidlo {
    private String znacka;
    private double spotreba;

    public Vozidlo(String znacka, double spotreba) {
        this.znacka = znacka;
        this.spotreba = spotreba;
    }

    public String getZnacka() {
        return znacka;
    }

    public void setZnacka(String znacka) {
        this.znacka = znacka;
    }

    public double getSpotreba() {
        return spotreba;
    }

    public void setSpotreba(double spotreba) {
        this.spotreba = spotreba;
    }
}
