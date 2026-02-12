package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String imie;
    private int wiek;
    private String kierunek;
    List<String> hobby = new ArrayList<>();

    // Konstruktor bezargumentowy (wymagany do deserializacji)
    public Student() {}

    public Student(String imie, int wiek, String kierunek, List<String> hobby) {
        this.imie = imie;
        this.wiek = wiek;
        this.kierunek = kierunek;
        this.hobby = hobby;
    }

    // Gettery i Settery
    public String getImie() { return imie; }
    public void setImie(String imie) { this.imie = imie; }
    public int getWiek() { return wiek; }
    public void setWiek(int wiek) { this.wiek = wiek; }
    public String getKierunek() { return kierunek; }
    public void setKierunek(String kierunek) { this.kierunek = kierunek; }
    public List<String> getHobby() {return hobby;}
    public void setHobby(List<String> hobby) {this.hobby = hobby;}
}