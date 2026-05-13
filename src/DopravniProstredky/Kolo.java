package DopravniProstredky;

import Rozhrani.IDopravniProstredek;

public class Kolo implements IDopravniProstredek {
    private String znacka;

    public Kolo(String znacka) {
        this.znacka = znacka;
    }

    public String getZnacka() {
        return znacka;
    }

    public void setZnacka(String znacka) {
        this.znacka = znacka;
    }

    @Override
    public String pohyb() {
        return "Jezdim po cyklostezce ";
    }


    @Override
    public String toString() {
        return "znacka   " + getZnacka() ;
    }
}
