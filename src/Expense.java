import java.time.LocalDate;

public class Expense {
    private final int id;
    private final double amount;
    private final String description;
    private final LocalDate date = LocalDate.now(); // needs to change
    private final Category category;

    public Expense(int id, double amount, String description, Category category) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return " id: " + id + " date: " + date + " amount: " + amount + " description: " + description + " category: " + category; // ultilizar /n
    }
}

