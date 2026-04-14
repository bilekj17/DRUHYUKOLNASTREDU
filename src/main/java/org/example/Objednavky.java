package org.example;

import java.sql.Date;

public class Objednavky {
    private int id;
    private String name;
    private Date date;
    private String item;
    private int pocet;
    private double unitPrice;
    private String note;

    public Objednavky(int id, String name, Date date, String item, int pocet, double unitPrice, String note) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.item = item;
        this.pocet = pocet;
        this.unitPrice = unitPrice;
        this.note = note;
    }

    public static Objednavky parseString(String text){
        String[] split = text.split(";");

        //=== podmínky ===
        try{
            Integer.parseInt(split[0]);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("id není číslo");
        }

        try{
            Date.valueOf(split[2]);
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Datum je ve špatném formátu");
        }

        if (Integer.parseInt(split[4]) < 0 || Double.parseDouble(split[5]) < 0){
            throw new IllegalArgumentException("quantity a cena jsou menší než 0");
        }

        int id = Integer.parseInt(split[0]);
        String name = split[1];
        Date date = Date.valueOf(split[2]);
        String item = split[3];
        int pocet = Integer.parseInt(split[4]);
        double unitPrice = Double.parseDouble(split[5]);
        String note = split[6];
        return new Objednavky(id, name, date, item, pocet, unitPrice, note);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getPocet() {
        return pocet;
    }

    public void setPocet(int pocet) {
        this.pocet = pocet;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
