package projekt;

import java.io.Serializable;

public class Samochody extends Pojazdy implements Serializable {

    public String naped;
    public String paliwo;
    public int konieMechaniczne;
    public double pojemnoscSilnika;
    public String skrzynieBiegow;


    Samochody(String marka, String model, String kolor, int przebieg, int rokProdukcji, String stan, int iloscWlascicieli, String rejstracja, String pochodzenie, int iloscBiegow, String naped, String paliwo,int koniemechaniczne,double pojemnosc,String skrzynia){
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
        this.naped = naped;
        this.paliwo = paliwo;
        this.konieMechaniczne = koniemechaniczne;
        this.pojemnoscSilnika = pojemnosc;
        this.skrzynieBiegow = skrzynia;
    }
    Samochody(){

    }

    boolean PodajiSprwadzSkrzynie(int stan) {
        if (stan == 1) {
            String skrzynia1 = "Automatyczna";
            this.skrzynieBiegow = skrzynia1;
            return true;
        } else if (stan == 2) {
            String skrzynia2 = "Manualna";
            this.skrzynieBiegow = skrzynia2;
            return true;
        } else {
            System.out.println("Podano nieprawidłową wartość dla wyboru skrzyni biegów (1-2).");
            return false;
        }
    }


    boolean PodajiSprawdzPaliwo(int stan){
        if(stan == 1){
            String paliwo1 = "Benzyna";
            this.paliwo = paliwo1;
            return true;
        } else if(stan == 2){
            String paliwo2 = "Diesel";
            this.paliwo = paliwo2;
            return true;
        } else if(stan == 3){
            String paliwo3 = "Prąd";
            this.paliwo = paliwo3;
            return true;
        }else{
            System.out.println("Podano nieprawidłową wartość (1-3).");
            return false;
        }
    }

    boolean PodajiSprawdzKonie(int konie){
        if(konie > 0 && konie < 1500){
            this.konieMechaniczne = konie;
            return true;
        }else {
            System.out.println("Podano nieprawidłową ilość koni mechanicznych (1-1499).");
            return false;
        }
    }


    boolean PodajiSprawdzPojemnoscSilnika(double pojemnosc){                        // podawana w litrach 1.6
        if(pojemnosc > 0.0 && pojemnosc < 20.0){
            this.pojemnoscSilnika = pojemnosc;
            return true;
        }else {
            System.out.println("Podano nieprawidłową pojemność silnika (0,1-19,9).");
            return false;
        }
    }

    boolean PodajiSprawdzNaped(int stan){
        if(stan ==1){
            String naped1 ="Przód";
            this.naped = naped1;
            return true;
        }else if(stan ==2){
            String naped2 = "Tył";
            this.naped=naped2;
            return true;
        }else if(stan == 3){
            String naped3= "4x4";
            this.naped = naped3;
            return true;
        }else {
            System.out.println("Podano nieprawidłową wartość. Wybierz z opcji 1 - 3.");
            return false;
        }
    }

    @Override
    public String toString(){
        return marka + " " + model + " " + kolor + " " + przebieg + " " + rokProdukcji + " " + stan + " " + iloscWlascicieli + " " + rejstracja + " " + pochodzenie + " " + iloscBiegow + " " + naped + " " + paliwo + " " + konieMechaniczne + " " + pojemnoscSilnika + " " + skrzynieBiegow;
    }
}