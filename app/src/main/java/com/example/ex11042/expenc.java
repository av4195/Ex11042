package com.example.ex11042;

/**
 *
 * <p>
 * This class represents a single expense object and contains database constants.
 */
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

    /**
     * Constructor for the expense object.
     * @param id The unique ID of the expense.
     * @param description A description of the expense.
     * @param amount The cost of the expense.
     * @param category The category the expense belongs to.
     * @param date The date the expense occurred.
     */
    public expenc(int id, String description, double amount, String category, String date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    /**
     * @return the unique ID of the expense.
     */
    public int getId() { return id; }

    /**
     * @return the description of the expense.
     */
    public String getDescription() { return description; }

    /**
     * @return the amount of the expense.
     */
    public double getAmount() { return amount; }

    /**
     * @return the category of the expense.
     */
    public String getCategory() { return category; }

    /**
     * @return the date of the expense.
     */
    public String getDate() { return date; }
}
