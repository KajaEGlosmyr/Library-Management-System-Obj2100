package com.example.demo64;

public class Bok {
    private String tittel;
    private String forfatter;
    private String sjanger;
    private int ledig;
    private int sum;

    public Bok(String tittel, String forfatter, String sjanger, int ledig, int sum) {
        this.tittel = tittel;
        this.forfatter = forfatter;
        this.sjanger = sjanger;
        this.ledig = ledig;
        this.sum = sum;
    }

    public String getTittel() {
        return this.tittel;
    }

    public String getForfatter() {
        return this.forfatter;
    }

    public String getSjanger() {
        return this.sjanger;
    }

    public String toString() {
        return this.tittel + ", " + this.forfatter + ", " + this.sjanger + ", " + this.ledig;
    }

    public String toStringToFile() {
        return this.tittel + "," + this.forfatter + "," + this.sjanger + "," + this.ledig + "," + this.sum;
    }
}