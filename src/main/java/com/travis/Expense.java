package com.travis;

public class Expense {
    private int id;
    private int amountSpent;
    private String item;
    private String date;

    public Expense() {}

   /*  public Expense(int id, int amountSpent, String item, String date) {
        this.id = id;
        this.amountSpent = amountSpent;
        this.item = item;
        this.date = date;
    } */


    public Expense(int id, int amountSpent, String item, String date) {
        this.id = id;
        this.amountSpent = amountSpent;
        this.item = item;
        this.date = date;
    }

    public Expense(int id, int amountSpent, String item) {
        this.id = id;
        this.amountSpent = amountSpent;
        this.item = item;
    }

    public Expense(int amountSpent, String item, String date) {
        this.amountSpent = amountSpent;
        this.item = item;
        this.date = date;
    }

    public Expense(int amountSpent, String item) {
        this.amountSpent = amountSpent;
        this.item = item;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAmountSpent() {
        return amountSpent;
    }

    public void setAmountSpent(int amountSpent) {
        this.amountSpent = amountSpent;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    
    

}
