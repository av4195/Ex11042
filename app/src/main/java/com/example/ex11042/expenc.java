package com.example.ex11042;

public class expenc {
    public static final String TABLE_NAME = "expenses";
    public static final String EXPENSE_ID = "id";
    public static final String DESCRIPTION = "description";
    public static final String AMOUNT = "amount";
    public static final String CATEGORY = "category";
    public static final String DATE = "date";

    private int id;
    private String description;
    private double amount;
    private String category;
    private String date;

    public expenc(int id, String description, double amount, String category, String date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
}
