import DopravniProstredky.Auto;
import Rozhrani.IDopravniProstredek;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<IDopravniProstredek> vozidla = new ArrayList<>();
        vozidla.add(new Auto("      Skoda     ", 8.0));
        vozidla.add(new DopravniProstredky.Kamion("    Iveco    ", 15.0));
        vozidla.add(new DopravniProstredky.Kolo("    Yamaha"));

        vozidla.stream().forEach(v -> System.out.println( v));


    }
}
