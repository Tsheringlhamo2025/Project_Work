import java.time.LocalDate;

public class Expense {

    private LocalDate date;
    private String item;
    private String category;
    private double price;

    // Constructor
    public Expense(String item, String category, double price) {
        this.date = LocalDate.now();
        this.item = item;
        this.category = category;
        this.price = price;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }

    public String getItem() {
        return item;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Display one expense
    public void displayExpense() {

        System.out.println("\nExpense Information");
        System.out.println("-------------------");
        System.out.println("Date: " + date);
        System.out.println("Item: " + item);
        System.out.println("Price: Nu. " + price);
        System.out.println("Category: " + category);
    }

    // Display expense as a table row
    public void displayRow() {

        System.out.printf("%-13s %-16s %-18s Nu. %.2f%n",
                date, item, category, price);
    }
}