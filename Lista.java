package projekt;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Collections;

public class Lista implements Serializable{

    String typPojazdu;
    static int ileDodanych;
    public ArrayList<Pojazdy> LPojazdy;

    Lista() {
        LPojazdy = new ArrayList<Pojazdy>();
        ileDodanych = 0;
    }

    public void dodajPozycje(Pojazdy p) {
        boolean powtarzaSie = false;

        for (Pojazdy lista : this.LPojazdy) {
            if (lista.marka.equals(p.marka) && lista.model.equals(p.model) && lista.rejstracja.equals(p.rejstracja)) {
                System.out.println("Pojazd znajduje się już na liście.");
                powtarzaSie = true;
                break;      // przerwanie pętli gdy znajdziemy duplikat, nie ma po co szukać dalej
            }
        }

        if (!powtarzaSie) {
            this.LPojazdy.add(p);
            ileDodanych++;
            System.out.println("Dodano pozycje do listy.");
        }
    }

    public void usunPozycje(int index) {
        // sprawdzenie czy lista nie jest pusta
        if (this.LPojazdy.isEmpty()) {
            System.out.println("Nie można usunąć - lista jest pusta!");
            return;
        }

        // sprawdzenie czy index jest w prawidłowym zakresie
        if (index < 0 || index >= this.LPojazdy.size()) {
            System.out.println("Nieprawidłowy index! Dostępne indeksy: 0 - " + (this.LPojazdy.size() - 1));
            return;
        }

        // pobierz pojazd przed usunięciem
        Pojazdy usuwanyPojazd = this.LPojazdy.get(index);

        // usuń pojazd
        this.LPojazdy.remove(index);
        ileDodanych--;

        System.out.println("Usunięto pojazd: " + usuwanyPojazd.marka + " " + usuwanyPojazd.model + " (index: " + index + ")");
        System.out.println("Pozostało pojazdów: " + this.LPojazdy.size());
    }

    public void edytujPozycje(int index) {
        // sprawdzenie czy lista jest pusta
        if (this.LPojazdy.isEmpty()) {
            System.out.println("Nie można edytować - lista jest pusta!");
            return; // Wyjście z metody
        }

        // sprawdzenie czy index jest poprawny
        if (index < 0 || index >= this.LPojazdy.size()) {
            System.out.println("Nieprawidłowy index! Dostępne indeksy: 0 - " + (this.LPojazdy.size() - 1));
            return; // wyjście z metody
        }
        System.out.println("Wybierz pole do edycji: ");
        System.out.println("1. Edytuj markę 2. Edytuj model 3. Edytuj kolor 4. Edytuj przebieg");
        Scanner sc = new Scanner(System.in);
        int ruch = sc.nextInt();
        switch (ruch) {
            case (1):
                System.out.println("Podaj nową markę: ");
                String marka = sc.next();
                this.LPojazdy.get(index).marka = marka;     // zmien dla obiektu o podanym indexie nazwe
                break;

            case (2):
                System.out.println("Podaj nowy model: ");
                String model = sc.next();
                this.LPojazdy.get(index).model = model;
                break;

            case (3):
                System.out.println("Podaj nowy kolor: ");
                String kolor = sc.next();
                this.LPojazdy.get(index).kolor = kolor;
                break;

            case (4):
                System.out.println("Podaj nowy przebieg: ");
                int przebieg = sc.nextInt();
                this.LPojazdy.get(index).przebieg = przebieg;
                break;

            default:
                System.out.println("Nieprawidłowy wybór pola do edycji!");

        }
    }

    public void sortujPoMarce() {       // sortowanie po marce, wykorzystuje metodę compareTo() z klasy Pojazdy
        Collections.sort(this.LPojazdy);
    }

    public void sortujPoSprawnosci() {
        Collections.sort(this.LPojazdy, new Comparator<Pojazdy>() {         // sortowanie z wlasnym comparatorem
            @Override
            public int compare(Pojazdy p1, Pojazdy p2) {
                if (p1.stan.equals("Sprawny") && p2.stan.equals("Niesprawny")) return -1;   // jeśli p1 sprawny, p2 niesprawny -> -1 (p1 przed p2)
                if (p1.stan.equals("Niesprawny") && p2.stan.equals("Sprawny")) return 1;    // odwrotnie
                return 0;                   // Jeśli ten sam stan -> 0 - bez zmian
            }
        });
    }

    public void sortujPoRokuProdukcji(boolean rosnąco) {            // parametr określaja kierunek sortowania
        Collections.sort(this.LPojazdy, new Comparator<Pojazdy>() {
            @Override
            public int compare(Pojazdy p1, Pojazdy p2) {            // porowanianie dwoch liczb, -1 jeśli a < b, 1 a > b
                if (rosnąco) {          // true
                    return Integer.compare(p1.rokProdukcji, p2.rokProdukcji);       // sortowanie rosnące (od najstarszego do najnowszego)
                } else {
                    return Integer.compare(p2.rokProdukcji, p1.rokProdukcji);       // sortowanie malejące
                }
            }
        });
    }


    @Override
    public String toString() {              // wyświetlenie listy w sout(lista)
        if (LPojazdy.isEmpty()) {
            return "Brak pojazdów na liście.";
        }

        StringBuilder tekst = new StringBuilder();          // StringBuilder do łączenia stringów
        tekst.append("Liczba pojazdów: ").append(LPojazdy.size()).append("\n");         // dodanie info o liczbie pojazdow

        for (int i = 0; i < LPojazdy.size(); i++) {             // petla przez wszystkie pojazdy
            Pojazdy pojazd = LPojazdy.get(i);                   // pobierz pojazd
            tekst.append("[").append(i).append("] ");           // index w nawiasie
            tekst.append(pojazd.toString()).append("\n");       // wywołanie toString() z klasy Pojazdy
        }

        return tekst.toString();                    // zwrócenie całego sformatowanego stringu listy
    }




    
   
    
    
}