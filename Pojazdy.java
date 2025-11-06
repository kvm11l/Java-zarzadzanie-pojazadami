package projekt;

import java.io.Serializable;

public class Pojazdy implements Serializable, Comparable<Pojazdy>{      // serializable - pozwala na zapis obiektów do pliku ; comparable - umożliwia sortowanie pojazdów
    public String marka;
    public String model;
    public String kolor;
    public int przebieg;
    public int rokProdukcji;
    public String stan;
    public int iloscWlascicieli;
    public String rejstracja;
    public String pochodzenie;
    public int iloscBiegow;


    Pojazdy(String marka, String model, String kolor, int przebieg, int rokProdukcji, String stan, int iloscWlascicieli, String rejstracja, String pochodzenie, int iloscBiegow){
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
    }
    Pojazdy(){

    }
    // sprawdzenie roku podanego jako argument  ; true jesli poprawny false jesli nie
    public boolean PodajiSprawdzRok(int rok){
        if(rok > 1900 && rok <= 2023){
            this.rokProdukcji = rok;
            return true;
        } else {
            System.out.println("Podano nieprawidłową datę produkcji samochodu (1900-2023).");
            return false;
        }
    }


    public boolean PodajiSprawdzPrzebieg(int przebieg0){
        if(przebieg0 >= 0 && przebieg0 < 999999){
            this.przebieg = przebieg0;
            return true;
        }else {
            System.out.println("Podano nieprawidłowy przebieg (0-999999).");
            return false;
        }
    }

    public boolean PodajiSprawdzMarke(String marka){
        int zawiera =0;
        for(int i=0;i<marka.length();i++){
            if(Character.isDigit(marka.charAt(i))){         // sprawdzenie czy znak jest cyfrą
                zawiera++;
            }
        } if(zawiera == 0){                 // jeśli nie zawiera liczby to jest poprawna
            this.marka = marka;
            return true;
        } else{
            System.out.println("Podano złą nazwę marki - marka nie może zawierać liczb");
            return false;
        }
    }



    public boolean PodajiSprawdzIloscBiegow(int ile){
        if(ile > 0 && ile <= 9){
            this.iloscBiegow = ile;
            return true;
        } else {
            System.out.println("Podaną złą ilość biegów pojazdu (1-9).");
            return false;
        }
    }

    public boolean PodajiSprawdzKolor(String kolor){
        int zawiera =0;
        for(int i =0;i<kolor.length();i++){
            if(Character.isDigit(kolor.charAt(i))){
                zawiera++;
            }
        }
        if (zawiera ==0 && kolor.length() > 0 && kolor.length() < 25){      // tak samo jak z marka
            this.kolor = kolor;
            return true;
        } else {
            System.out.println("Podano nieprawidłowy kolor - kolor nie może zawierać liczb oraz musi mięc max. 25 znaków");
            return false;
        }
    }

    public boolean iluWlascicieli(int ilu){
        if(ilu > 0 && ilu < 100){
            this.iloscWlascicieli = ilu;
            return true;
        } else {
            System.out.println("Podano nieprawidłową ilość właścicieli (1-99).");
            return false;
        }
    }



    public boolean PodajiSprawdzRejstracja(String tablica){
        if(tablica.length()>=4 && tablica.length()<9 && Character.isLetter(tablica.charAt(0))){     // czy zaczyna sie od litery i w przedziale 4-8
            this.rejstracja = tablica;
            return true;
        } else {
            System.out.println("Podana tablica rejestracyjna nie jest poprawna (5-7 znaków, zaczyna się od litery).");
            return false;
        }
    }

    public boolean PodajiSprawdzPochodzenie(String kraj){
        int zawiera =0;
        for(int i =0;i<kraj.length();i++){
            if(Character.isDigit(kraj.charAt(i))){          // jesli w Stringu jest liczba to zwiększ zawiera
                zawiera++;
            }
        }
        if (zawiera ==0){
            this.pochodzenie = kraj;
            return true;
        } else {
            System.out.println("Podano nieprawidłowy kraj pochodzenia (nie może zawierać liczb).");
            return false;
        }
    }



    public boolean PodajiSprawdzStan(boolean stan){
        if(stan){
            String stan1 = "Sprawny";       // przekazana wartosc true zmienia stan obiektu
            this.stan = stan1;
        } else {
            String stan2= "Niesprawny";
            this.stan = stan2;
        }
        return true;
    }


    @Override
    public String toString(){           // wyświetlanie pod wywołania listy w sout(lista)
        return marka + " " + model + " " + kolor + " " + przebieg + " " + rokProdukcji + " " + stan + " " + iloscWlascicieli + " " + rejstracja + " " + pochodzenie + " " + iloscBiegow;
    }

    @Override
    public int compareTo(Pojazdy o) {
        return this.marka.compareTo(o.marka);
    }
}