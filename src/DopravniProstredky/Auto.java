 package DopravniProstredky;

import Rozhrani.IDopravniProstredek;
import Rozhrani.ISpotrebaPaliva;

public class Auto  extends Vozidlo implements IDopravniProstredek, ISpotrebaPaliva {

    public Auto(String znacka, double spotreba) {
        super(znacka, spotreba);
    }

    @Override
    public String pohyb() {
        return "Auto se pohybuje po silnici.";

    }

    @Override
    public double spotrebaPaliva() {
        return getSpotreba();
    }

    @Override
    public String toString() {
        return "znacka   " + getZnacka() + "spotreba    " + getSpotreba();
    }
}
