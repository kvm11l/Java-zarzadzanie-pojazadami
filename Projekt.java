package projekt;

import java.io.*;
import java.util.Scanner;

public class Projekt implements Serializable {

    public static void infoMenu(){          // aby nie przepisywac ciagle menu
        System.out.println("\nRuch po menu:");
        System.out.println("1. Dodawanie pojazdów do listy.\n2. Usuwanie pojazdów z listy.\n3. Wyświetlenie aktualnie dodanych pojazdów do listy.\n4. Modyfikowanie elementów listy.\n5. Wyszukanie danych na podstawie kryterium.\n6. Sortowanie na podstawie elementów.\n7. Import danych z pliku binarnego. \n8. Zapis listy do pliku binarnego.\n9. Import listy z pliku tekstowego.\n10. Zapis listy do pliku tekstowego.  \n11. Zakończenie programu.");
    }

    private static boolean isValidVehicleData(String[] dane, int numerLinii) {
        try {
            // sprawdź czy liczby są w zakresach
            int przebieg = Integer.parseInt(dane[3]);
            int rok = Integer.parseInt(dane[4]);

            if (przebieg < 0 || przebieg > 999999) {
                System.out.println("Linia " + numerLinii + ": Nieprawidłowy przebieg: " + przebieg);
                return false;
            }
            if (rok < 1900 || rok > 2023) {
                System.out.println("Linia " + numerLinii + ": Nieprawidłowy rok: " + rok);
                return false;
            }

            return true;
        } catch (NumberFormatException e) {
            System.out.println("Linia " + numerLinii + ": Błąd parsowania liczby");
            return false;
        }
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        Lista lista1 = new Lista();
        infoMenu();
        for (int ruch = sc.nextInt(); ruch != 11; ruch = sc.nextInt()) {
            switch (ruch) {
                case (1):
                    System.out.println("Podaj typ pojazdu:\n1. Samochód\n2. Motocykl");
                    int typ;
                    typ = sc.nextInt();
                    if (typ == 1) {
                        System.out.println("Podaj dane Samochodu:");
                        Samochody sam = new Samochody();

                        // marka z walidacją
                        while (true) {
                            System.out.println("Podaj markę:");
                            String marka = sc.next();
                            if (sam.PodajiSprawdzMarke(marka))
                                break;      // wyjście z pętli gdy użytkownik poda poprawną markę
                        }

                        // Model
                        System.out.println("Podaj model: ");
                        sam.model = sc.next();

                        // kolor z walidacją - do while
                        String kolor;
                        do {
                            System.out.println("Podaj kolor: ");
                            kolor = sc.next();
                        } while (!sam.PodajiSprawdzKolor(kolor));       // jesli błąd kontynuj pętlę

                        // przebieg z walidacją
                        int przebieg;
                        while (true) {              // powtarzana do momentu podania poprawnego przebiegu
                            System.out.println("Podaj przebieg: ");
                            if (sc.hasNextInt()) {              // jesli podany został int
                                przebieg = sc.nextInt();
                                if (sam.PodajiSprawdzPrzebieg(przebieg))        // wywolanie metody sprawdzajacej
                                    break;              // dane poprawne - wyjscie z petli
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawny przebieg (0-999999).");
                                sc.next(); // Wyczyść błędne dane
                            }
                        }

                        // rok produkcji z walidacją
                        int rok;
                        while (true) {
                            System.out.println("Podaj rok produkcji: ");
                            if (sc.hasNextInt()) {
                                rok = sc.nextInt();
                                if (sam.PodajiSprawdzRok(rok)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawny rok (1900-2023).");
                                sc.next();
                            }
                        }

                        // stan z walidacją
                        while (true) {
                            System.out.println("Wybierz stan: (1 - sprawny | 2 - niesprawny)");
                            int stan = sc.nextInt();
                            boolean stanu = false;
                            if (stan == 1) {
                                stanu = true;
                                sam.PodajiSprawdzStan(stanu);
                                break;
                            } else if (stan == 2) {
                                stanu = false;
                                sam.PodajiSprawdzStan(stanu);
                                break;
                            } else {
                                System.out.println("Podano niewłaściwą wartość spróbuj ponownie.");
                            }
                        }

                        // ilość właścicieli z walidacją
                        int ilosc;
                        while (true) {
                            System.out.println("Podaj ilość właścicieli: ");
                            if (sc.hasNextInt()) {
                                ilosc = sc.nextInt();
                                if (sam.iluWlascicieli(ilosc)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną ilość (1-99).");
                                sc.next();
                            }
                        }

                        // rejestracja z walidacją
                        while (true) {
                            System.out.println("Podaj rejestrację (nie oddzielaj spacją):");
                            String rejstracja = sc.next();
                            if (sam.PodajiSprawdzRejstracja(rejstracja)) break;
                        }

                        // pochodzenie z walidacją
                        while (true) {
                            System.out.println("Podaj pochodzenie pojazdu: ");
                            String kraj = sc.next();
                            if (sam.PodajiSprawdzPochodzenie(kraj)) break;
                        }

                        // ilość biegów z walidacją
                        int biegi;
                        while (true) {
                            System.out.println("Podaj ilość posiadanych biegów:");
                            if (sc.hasNextInt()) {
                                biegi = sc.nextInt();
                                if (sam.PodajiSprawdzIloscBiegow(biegi)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną ilość biegów (1-16).");
                                sc.next();
                            }
                        }

                        // skrzynia biegów z walidacją
                        while (true) {
                            System.out.println("Wybierz skrzynię biegów (1 - skrzynia automatyczna | 2 - skrzynia manualna):");
                            int skrzynia = sc.nextInt();
                            if (sam.PodajiSprwadzSkrzynie(skrzynia)) break;
                        }

                        // pojemność silnika z walidacją
                        double pojemnosc;
                        while (true) {
                            System.out.println("Podaj pojemnosc silnika (w litrach): ");
                            if (sc.hasNextDouble()) {
                                pojemnosc = sc.nextDouble();
                                if (sam.PodajiSprawdzPojemnoscSilnika(pojemnosc)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną pojemność (0,1-19,9).");
                                sc.next();
                            }
                        }

                        // konie mechaniczne z walidacją
                        int konie;
                        while (true) {
                            System.out.println("Podaj ilosc koni mechanicznych: ");
                            if (sc.hasNextInt()) {
                                konie = sc.nextInt();
                                if (sam.PodajiSprawdzKonie(konie)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną ilość koni (1-1499).");
                                sc.next();
                            }
                        }

                        // napęd z walidacją
                        while (true) {
                            System.out.println("Wybierz napęd pojazdu(1 - przód | 2 - tył | 3 - 4x4): ");
                            int naped = sc.nextInt();
                            if (sam.PodajiSprawdzNaped(naped)) break;
                        }

                        // paliwo z walidacją
                        while (true) {
                            System.out.println("Wybierz paliwo (1 - benzyna | 2 - diesel | 3 - prąd):");
                            int paliwo = sc.nextInt();
                            if (sam.PodajiSprawdzPaliwo(paliwo)) break;
                        }

                        lista1.dodajPozycje(sam);
                        System.out.println("Oto dodano samochód: \n" + sam);
                        break;

                    }

                    if (typ == 2) {
                        System.out.println("Podaj dane motocykla:");
                        Motocykle moto = new Motocykle();

                        // marka z walidacją
                        String marka;
                        do {
                            System.out.println("Podaj markę: ");
                            marka = sc.next();
                        } while(!moto.PodajiSprawdzMarke(marka));

                        System.out.println("Podaj model: ");
                        moto.model = sc.next();

                        // kolor z walidacją
                        String kolor;
                        do {
                            System.out.println("Podaj kolor: ");
                            kolor = sc.next();
                        } while(!moto.PodajiSprawdzKolor(kolor));

                        // przebieg z walidacją
                        int przebieg;
                        while (true) {
                            System.out.println("Podaj przebieg: ");
                            if (sc.hasNextInt()) {
                                przebieg = sc.nextInt();
                                if (moto.PodajiSprawdzPrzebieg(przebieg)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawny przebieg (0-999999).");
                                sc.next(); // Wyczyść błędne dane
                            }
                        }

                        // rok produkcji z walidacją
                        int rok;
                        while (true) {
                            System.out.println("Podaj rok produkcji: ");
                            if (sc.hasNextInt()) {
                                rok = sc.nextInt();
                                if (moto.PodajiSprawdzRok(rok)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawny rok (1900-2023).");
                                sc.next();
                            }
                        }

                        // stan z walidacją
                        while (true) {
                            System.out.println("Wybierz stan: (1 - sprawny | 2 - niesprawny)");
                            if (sc.hasNextInt()) {
                                int stan = sc.nextInt();
                                boolean stanu = false;
                                if (stan == 1) {
                                    stanu = true;
                                    moto.PodajiSprawdzStan(stanu);
                                    break;
                                } else if (stan == 2) {
                                    stanu = false;
                                    moto.PodajiSprawdzStan(stanu);
                                    break;
                                } else {
                                    System.out.println("Podano niewłaściwą wartość. Wybierz 1 lub 2.");
                                }
                            } else {
                                System.out.println("To nie jest liczba! Wybierz 1 (sprawny) lub 2 (niesprawny).");
                                sc.next();
                            }
                        }

                        // ilość właścicieli z walidacją
                        int ilosc;
                        while (true) {
                            System.out.println("Podaj ilość właścicieli: ");
                            if (sc.hasNextInt()) {
                                ilosc = sc.nextInt();
                                if (moto.iluWlascicieli(ilosc)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną ilość (1-99).");
                                sc.next();
                            }
                        }

                        // rejestracja z walidacją
                        String rejstracja;
                        do {
                            System.out.println("Podaj rejestrację (nie oddzielaj spacją):");
                            rejstracja = sc.next();
                        } while(!moto.PodajiSprawdzRejstracja(rejstracja));

                        // pochodzenie z walidacją
                        String kraj;
                        do {
                            System.out.println("Podaj pochodzenie pojazdu: ");
                            kraj = sc.next();
                        } while(!moto.PodajiSprawdzPochodzenie(kraj));

                        // ilość biegów z walidacją
                        int biegi;
                        while (true) {
                            System.out.println("Podaj ilość posiadanych biegów:");
                            if (sc.hasNextInt()) {
                                biegi = sc.nextInt();
                                if (moto.PodajiSprawdzIloscBiegow(biegi)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną ilość biegów (1-16).");
                                sc.next();
                            }
                        }

                        // typ silnika z walidacją
                        int typSilnika;
                        while (true) {
                            System.out.println("Wybierz typ silnika (1 - dwusuw | 2 - czterosuw | 3 - inny):");
                            if (sc.hasNextInt()) {
                                typSilnika = sc.nextInt();
                                if (moto.PodajiSprawdzTypSilnika(typSilnika)) break;
                            } else {
                                System.out.println("To nie jest liczba! Wybierz 1, 2 lub 3.");
                                sc.next();
                            }
                        }

                        // pojemnosc silnika z walidacją
                        double poj;
                        while (true) {
                            System.out.println("Podaj pojemność silnika (w litrach np. 0,6):");
                            if (sc.hasNextDouble()) {
                                poj = sc.nextDouble();
                                if (moto.PodajiSprawdzPojemnosc(poj)) break;
                            } else {
                                System.out.println("To nie jest liczba! Podaj poprawną pojemność (0.1-9.9).");
                                sc.next();
                            }
                        }

                        System.out.println("Oto dodany motocykl: \n" + moto);
                        lista1.dodajPozycje(moto);
                        infoMenu();
                        break;
                    }


                case (2):
                    // sprawdzenie czy lista jest pusta
                    if (lista1.LPojazdy.isEmpty()) {
                        System.out.println("Nie można usunąć - lista jest pusta!");
                        infoMenu();
                        break;          // list pusta - wyjscie z case, jesli nie to dalej
                    }

                    // wyświetl dostępne pojazdy do usunięcia
                    System.out.println("Dostępne pojazdy do usunięcia:");
                    for (int i = 0; i < lista1.LPojazdy.size(); i++) {
                        Pojazdy p = lista1.LPojazdy.get(i);         // przypisanie do zmiennej zamiast lista1.LPojazdy.get(i).model
                        System.out.println(i + ". " + p.marka + " " + p.model + " (" + p.rejstracja + ")");
                    }

                    // pobierz index z walidacją
                    int index;          // wybrany index
                    while (true) {
                        System.out.println("Podaj index pojazdu, który chcesz usunąć (0 - " + (lista1.LPojazdy.size() - 1) + "):");
                        if (sc.hasNextInt()) {
                            index = sc.nextInt();
                            // czy index jest w prawidłowym zakresie
                            if (index >= 0 && index < lista1.LPojazdy.size()) {
                                break; // poprawny index - wychodzimy z pętli while, jedyne wyjscie z petli
                            } else {
                                System.out.println("Nieprawidłowy index! Podaj liczbę od 0 do " + (lista1.LPojazdy.size() - 1));
                            }
                        } else {
                            System.out.println("To nie jest liczba! Podaj poprawny index.");
                            sc.next(); // wyczyść błędne dane
                        }
                    }
                    // wykonywane przy podaniu poprawnego indexu
                    lista1.usunPozycje(index);
                    infoMenu();
                    break;


                case (3):
                    System.out.println("\nPola dla samochodów: 1. Marka 2. Model 3. Kolor 4. Przebieg 5. Rok produkcji 6. Stan 7. Ilość właścicieli 8. Rejstracja 9. Pochodzenie 10. Ilość biegów 11. Napęd 12. Paliwo 13. Konie mechaniczne 14. Pojemność silnika 15. Skrzynia biegów\nPola dla motocykli: 1. Marka 2. Model 3. Kolor 4. Przebieg 5. Rok produkcji 6. Stan 7. Ilość właścicieli 8. Rejstracja 9. Pochodzenie 10. Ilość biegów 11. Pojemnosc 12. Typ silnika 13. Paliwo\n");
                    if (lista1.LPojazdy.size() > 0) {
                        System.out.println("Na liście znajdują się obecnie: ");
                        System.out.println(lista1);             // toString z klasy Lista
                    } else {
                        System.out.println("Lista jest obecnie pusta.");
                    }
                    infoMenu();
                    break;


                case (4):
                    // sprawdzenie czy lista jest pusta
                    if (lista1.LPojazdy.isEmpty()) {
                        System.out.println("Nie można edytować - lista jest pusta!");
                        infoMenu();
                        break; // przerwanie case powrot od menu
                    } else {
                        System.out.println("Podaj index pozycji, którą chcesz edytować (indexowanie rozpoczyna się od 0): ");
                        int index2 = sc.nextInt();
                        lista1.edytujPozycje(index2);
                    }
                    break;


                case (5):
                    // sprawdzenie czy lista nie jest pusta, jesli pustaw wyswietlenie infomracji oraz opcji menu
                    if (lista1.LPojazdy.isEmpty()) {
                        System.out.println("Nie można wyszukać - lista jest pusta!");
                        infoMenu();
                        break;      // wyjscie z case
                    }

                    System.out.println("Wybierz pole na podstawie, którego chcesz wyszukać obiekty:");
                    System.out.println("1. Marka 2. Model 3. Kolor 4. Rok produkcji");
                    int pole = sc.nextInt();            // wybor uzytkownika

                    int znalezione = 0;                 // licznik znalezionych pojazdów

                    switch (pole) {
                        case (1):
                            System.out.println("Podaj markę pojazdów które chcesz wyszukać: ");
                            String marka = sc.next();
                            System.out.println("Wyniki wyszukiwania dla marki: " + marka);
                            System.out.println("==========================================");

                            for (int i = 0; i < lista1.LPojazdy.size(); i++) {                  // przejscie przez wszystkie pojazdy na liscie
                                if (lista1.LPojazdy.get(i).marka.equalsIgnoreCase(marka)) {         // porownanie marki pojazdu z wpisana marka pojazdu + ignoruj wielkość liter
                                    System.out.println("[" + i + "] " + lista1.LPojazdy.get(i));
                                    znalezione++;
                                }
                            }
                            break;

                        case (2):
                            System.out.println("Podaj model pojazdów które chcesz wyszukać: ");
                            String model = sc.next();
                            System.out.println("Wyniki wyszukiwania dla modelu: " + model);
                            System.out.println("===========================================");

                            for (int i = 0; i < lista1.LPojazdy.size(); i++) {
                                if (lista1.LPojazdy.get(i).model.equalsIgnoreCase(model)) {     // jak wyzej
                                    System.out.println("[" + i + "] " + lista1.LPojazdy.get(i));
                                    znalezione++;
                                }
                            }
                            break;

                        case (3):
                            System.out.println("Podaj kolor pojazdów które chcesz wyszukać: ");
                            String kolor = sc.next();
                            System.out.println("Wyniki wyszukiwania dla koloru: " + kolor);
                            System.out.println("==========================================");

                            for (int i = 0; i < lista1.LPojazdy.size(); i++) {
                                if (lista1.LPojazdy.get(i).kolor.equalsIgnoreCase(kolor)) {         // jak wyzej
                                    System.out.println("[" + i + "] " + lista1.LPojazdy.get(i));
                                    znalezione++;
                                }
                            }
                            break;

                        case (4):
                            System.out.println("Podaj rok produkcji pojazdów które chcesz wyszukać: ");
                            int rok = sc.nextInt();
                            System.out.println("Wyniki wyszukiwania dla roku: " + rok);
                            System.out.println("======================================");

                            for (int i = 0; i < lista1.LPojazdy.size(); i++) {
                                if (lista1.LPojazdy.get(i).rokProdukcji == rok) {               // jak wyzej tylko bez equalsignorecase bo porowananie do liczby
                                    System.out.println("[" + i + "] " + lista1.LPojazdy.get(i));
                                    znalezione++;
                                }
                            }
                            break;

                        default:
                            System.out.println("Nieprawidłowy wybór pola! Wybierz 1-4.");
                            break;
                    }

                    // Podsumowanie wyszukiwania
                    if (znalezione > 0) {           // jesli zostalo cos znalezione
                        System.out.println("\nZnaleziono: " + znalezione + " pojazdów.");
                    } else {                        // jesli nic nie bylo
                        System.out.println("\nNie znaleziono żadnych pojazdów spełniających kryteria.");
                    }
                    infoMenu();
                    break;


                case (6):
                    if (lista1.LPojazdy.isEmpty()) {        // sprawdzenie czy lista nie jest pusta
                        System.out.println("Nie można sortować - lista jest pusta!");
                        infoMenu();
                        break;
                    }

                    System.out.println("Wybierz sortowanie:");
                    System.out.println("1. Sortowanie alfabetyczne po marce (A-Z)");
                    System.out.println("2. Sortowanie po sprawności (najpierw sprawne)");
                    System.out.println("3. Sortowanie po roku produkcji");
                    int ruchsort = sc.nextInt();

                    switch (ruchsort) {         // wybor i wywołanie metody
                        case (1):
                            lista1.sortujPoMarce();
                            System.out.println("Posortowano alfabetycznie po marce (A-Z)");
                            break;

                        case (2):
                            lista1.sortujPoSprawnosci();
                            System.out.println("Posortowano po sprawności (najpierw sprawne)");
                            break;

                        case (3):
                            System.out.println("Wybierz kierunek sortowania:");
                            System.out.println("1. Od najstarszego do najnowszego");
                            System.out.println("2. Od najnowszego do najstarszego");
                            int kierunek = sc.nextInt();

                            if (kierunek == 1) {
                                lista1.sortujPoRokuProdukcji(true);         // przekazanie true - sortowanie rosnące
                                System.out.println("Posortowano od najstarszego do najnowszego");
                            } else if (kierunek == 2) {
                                lista1.sortujPoRokuProdukcji(false);
                                System.out.println("Posortowano od najnowszego do najstarszego");
                            } else {
                                System.out.println("Nieprawidłowy wybór kierunku!");
                            }
                            break;

                        default:
                            System.out.println("Nieprawidłowy wybór sortowania!");
                            break;
                    }

                    if (ruchsort >= 1 && ruchsort <= 3) {       // jeśli wybrana została opcja od 1 do 3 to wyświetlana jest posortowana lista
                        System.out.println("\nPosortowana lista:");
                        System.out.println(lista1);
                    }
                    infoMenu();
                    break;


                case (7):
                    System.out.println("Podaj nazwę pliku bajtowego:");
                    String nazwaplikubajtowego = sc.next();

                    // Try-with-resources dla automatycznego zamykania, fileinput otwiera plik, objectinput strumień obiektów
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nazwaplikubajtowego))) {

                        // odczytuje obiekt z pliku i rzutujemy go na typ Lista
                        Lista wczytanaLista = (Lista) ois.readObject();     // readobject - deserializuje obiekt z postaci binarnej, (Lista) konwersja na Lista

                        // skopiuj wszystkie pojazdy z wczytanej listy do aktualnej listy
                        int liczbaWczytanychBaj = 0;
                        for (Pojazdy pojazd : wczytanaLista.LPojazdy) {
                            lista1.dodajPozycje(pojazd);
                            liczbaWczytanychBaj++;
                        }

                        System.out.println("Udany odczyt z pliku bajtowego: " + nazwaplikubajtowego);
                        System.out.println("Wczytano " + liczbaWczytanychBaj + " pojazdów");
                        System.out.println("Łączna liczba pojazdów na liście: " + lista1.LPojazdy.size());

                        // Wyświetl wczytane pojazdy
                        if (liczbaWczytanychBaj > 0) {
                            System.out.println("\nWczytane pojazdy:");
                            System.out.println(wczytanaLista);
                        }
                    // obsługa wyjątków
                    } catch (FileNotFoundException e) {
                        System.out.println("Plik nie znaleziony: " + nazwaplikubajtowego);
                    } catch (ClassNotFoundException e) {
                        System.out.println("Błąd klasowy - nieprawidłowy format pliku: " + e.getMessage());
                    } catch (IOException e) {
                        System.out.println("Błąd odczytu pliku: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Nieoczekiwany błąd: " + e.getMessage());
                    }
                    infoMenu();
                    break;


                case (8):
                    // sprawdzenie czy lista nie jest pusta
                    if (lista1.LPojazdy.isEmpty()) {
                        System.out.println("Nie można zapisać - lista jest pusta!");
                        infoMenu();
                        break;
                    }

                    System.out.println("Proszę podać nazwę pliku pod jaką zostanie zapisana lista (zapis bajtowy):");
                    String nazwapliku = sc.next();

                    // sprawdzenie czy nazwa pliku nie jest pusta
                    if (nazwapliku == null || nazwapliku.trim().isEmpty()) {
                        System.out.println("Nazwa pliku nie może być pusta!");
                        infoMenu();
                        break;
                    }

                    // dodaj rozszerzenie .dat jeśli nie ma (jesli nie zawiera . to dodajemy .dat)
                    if (!nazwapliku.contains(".")) {
                        nazwapliku += ".dat";
                    }

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nazwapliku))) {   // utworzenie strumienia wyjsciwoego
                        oos.writeObject(lista1);            // zapis listy do pliku
                        System.out.println("Udany zapis do pliku bajtowego: " + nazwapliku);
                        System.out.println("Zapisano " + lista1.LPojazdy.size() + " pojazdów.");

                    } catch (FileNotFoundException e) {     // wyjatek gdy nie mozna utworzyć pliku
                        System.out.println("Nie można utworzyć pliku: " + e.getMessage());
                    } catch (IOException e) {               // błąd we/wy podczas zapisu
                        System.out.println("Błąd podczas zapisu: " + e.getMessage());
                    } catch (Exception e) {                 // inne wyjątki
                        System.out.println("Nieoczekiwany błąd: " + e.getMessage());
                    }
                    infoMenu();
                    break;

                case (9):
                    System.out.println("Podaj nazwę pliku tekstowego: ");
                    String nazwa = sc.next();

                    int liczbaWczytanych = 0;
                    int liczbaBledow = 0;

                    try (BufferedReader BR = new BufferedReader(new FileReader(nazwa))) {
                        String linia;               // aktualnie czytania linia
                        int numerLinii = 0;

                        System.out.println("Rozpoczęto wczytywanie z pliku: " + nazwa);

                        while ((linia = BR.readLine()) != null) {       // czytanie pliku linia po linii
                            numerLinii++;
                            linia = linia.trim();                       // usuwanie białych znaków

                            if (linia.isEmpty() || linia.startsWith("#")) { // pomijaj komentarze oraz puste linie
                                continue;
                            }

                            try {
                                String[] slowa = linia.split("\\s+"); // dziel po jednym lub więcej białych znaków

                                switch (slowa.length) {
                                    case 15:                // jesli 15 pol to samochod
                                        // walidacja danych dla samochodu
                                        if (isValidVehicleData(slowa, numerLinii)) {            // wywołanie metody walidacji danych samochodu
                                            int przebieg = Integer.parseInt(slowa[3]);
                                            int rokprodukcji = Integer.parseInt(slowa[4]);
                                            int iloscwlasciceli = Integer.parseInt(slowa[6]);
                                            int iloscbiegow = Integer.parseInt(slowa[9]);
                                            int koniemechaniczne = Integer.parseInt(slowa[12]);
                                            double pojemnosc = Double.parseDouble(slowa[13]);

                                            Samochody samochod = new Samochody(slowa[0], slowa[1], slowa[2], przebieg, rokprodukcji,
                                                    slowa[5], iloscwlasciceli, slowa[7], slowa[8], iloscbiegow,
                                                    slowa[10], slowa[11], koniemechaniczne, pojemnosc, slowa[14]);      // tworzenie obiektu z danych
                                            lista1.dodajPozycje(samochod);
                                            liczbaWczytanych++;
                                        } else {
                                            liczbaBledow++;
                                        }
                                        break;

                                    case 13:            // jesli 13 pol to motocykl
                                        // Walidacja danych dla motocykla
                                        if (isValidVehicleData(slowa, numerLinii)) {
                                            int przebieg = Integer.parseInt(slowa[3]);
                                            int rokprodukcji = Integer.parseInt(slowa[4]);
                                            int iloscwlasciceli = Integer.parseInt(slowa[6]);
                                            int iloscbiegow = Integer.parseInt(slowa[9]);
                                            double pojemnosc = Double.parseDouble(slowa[10]);

                                            Motocykle motor = new Motocykle(slowa[0], slowa[1], slowa[2], przebieg, rokprodukcji,
                                                    slowa[5], iloscwlasciceli, slowa[7], slowa[8], iloscbiegow,
                                                    pojemnosc, slowa[11], slowa[12]);
                                            lista1.dodajPozycje(motor);
                                            liczbaWczytanych++;
                                        } else {
                                            liczbaBledow++;
                                        }
                                        break;

                                    default:        // jesli nie jest ani 13 ani 15 - niepoprawne
                                        System.out.println("Linia " + numerLinii + ": Nieprawidłowa liczba pól (" + slowa.length + ")");
                                        liczbaBledow++;
                                }

                            } catch (NumberFormatException e) {         // blad konwersji
                                System.out.println("Linia " + numerLinii + ": Błąd konwersji liczby");
                                liczbaBledow++;
                            } catch (Exception e) {                     // inne bledy
                                System.out.println("Linia " + numerLinii + ": Błąd - " + e.getMessage());
                                liczbaBledow++;
                            }
                        }

                        System.out.println("\nPODSUMOWANIE");
                        System.out.println("Pomyślnie wczytanych: " + liczbaWczytanych);
                        System.out.println("Błędów: " + liczbaBledow);
                        System.out.println("Łącznie pojazdów: " + lista1.LPojazdy.size());

                    } catch (FileNotFoundException e) {     // gdy plik nie istnieje lub blad we/wy
                        System.out.println("Nie znaleziono pliku: " + nazwa);
                    } catch (IOException e) {
                        System.out.println("Błąd I/O: " + e.getMessage());
                    }
                    infoMenu();         // wyswietlenie menu po operacji
                    break;              // wyjscie z case


                case (10):
                    if (lista1.LPojazdy.isEmpty()) {
                        System.out.println("Nie można zapisać - lista jest pusta!");
                        infoMenu();
                        break;
                    }

                    System.out.println("Podaj nazwę pliku tekstowego do zapisu:");
                    String nazwaPlikuTekst = sc.next();

                    if (!nazwaPlikuTekst.contains(".")) {       // jesli w nazwie nie ma .txt
                        nazwaPlikuTekst += ".txt";              // dodaj .txt
                    }

                    try (PrintWriter writer = new PrintWriter(new FileWriter(nazwaPlikuTekst))) {
                        for (Pojazdy pojazd : lista1.LPojazdy) {
                            writer.println(pojazd.toString());      // dla kazdego pojazdu na liście wywołuje metodę toString(), wynik jako pojedyncza linia w pliku
                        }
                        System.out.println("Pomyślnie zapisano " + lista1.LPojazdy.size() + " pojazdów do pliku: " + nazwaPlikuTekst);
                    } catch (IOException e) {
                        System.out.println("Błąd podczas zapisu do pliku: " + e.getMessage());
                    }
                    break;


                default:
                    System.out.println("Wybrano złą opcję. Możliwe opcję to zakres 1-11.");
            }

        }
    }
}


