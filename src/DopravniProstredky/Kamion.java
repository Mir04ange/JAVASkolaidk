package DopravniProstredky;

import Rozhrani.IDopravniProstredek;
import Rozhrani.ISpotrebaPaliva;

public class Kamion extends Vozidlo implements IDopravniProstredek, ISpotrebaPaliva {
    public Kamion(double znacka, double spotreba) {
        super(znacka, spotreba);
    }




    @Override
    public String pohyb() {
        return "Pohybuju se po ceste a dalnicich ";
    }

    @Override
    public double spotrebaPaliva() {
        return getSpotreba();
    }
}
