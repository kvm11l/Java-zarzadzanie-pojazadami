package projekt;

import java.io.Serializable;

public class Motocykle extends Pojazdy implements Serializable {
    public double pojemnosc;
    public String typSilnika;
    public String paliwo;

    Motocykle(){
        this.paliwo = "Benzyna";
    }
    Motocykle(String marka, String model, String kolor, int przebieg, int rokProdukcji, String stan, int iloscWlascicieli, String rejstracja, String pochodzenie, int iloscBiegow, double pojemnosc, String typ, String paliwo){
        this.marka = marka;
        this.model = model;
        this.kolor = kolor;
        this.przebieg = przebieg;
        this.rokProdukcji = rokProdukcji;
        this.stan =stan;
        this.iloscWlascicieli = iloscWlascicieli;
        this.rejstracja = rejstracja;
        this.pochodzenie = pochodzenie;
        this.iloscBiegow = iloscBiegow;
        this.pojemnosc = pojemnosc;
        this.typSilnika = typ;
        this.paliwo = paliwo;
    }

    boolean PodajiSprawdzTypSilnika(int typ){
        if(typ == 1){
            String typ1 = "Dwusuw";
            this.typSilnika = typ1;
            return true;
        } else if(typ == 2){
            String typ2 = "Czterosuw";
            this.typSilnika = typ2;
            return true;
        }else if ( typ == 3){
            String typ3 = "Inny";
            this.typSilnika = typ3;
            return true;
        }else {
            System.out.println("Podano nieprawidłową wartość (1-3).");
            return false;
        }
    }

    boolean PodajiSprawdzPojemnosc (double pojemnosc){                        // podawana w litrach
        if(pojemnosc > 0.0 && pojemnosc < 10.0){
            this.pojemnosc = pojemnosc;
            return true;
        }else {
            System.out.println("Podano nieprawidłową pojemność silnika (0,1-9,9).");
            return false;
        }
    }

    @Override
    public String toString(){
        return marka + " " + model + " " + kolor + " " + przebieg + " " + rokProdukcji + " " + stan + " " + iloscWlascicieli + " " + rejstracja + " " + pochodzenie + " " + iloscBiegow + " "+ paliwo + " " + pojemnosc + " " + typSilnika;
    }
}