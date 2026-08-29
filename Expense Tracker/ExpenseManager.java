import java.time.LocalDate;
import java.util.ArrayList;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();

    private double monthlyBudget;

    // ==============================
    // ADD EXPENSE
    // ==============================

    public void addExpense(Expense ex) {
        expenses.add(ex);
    }


    // ==============================
    // VIEW EXPENSES
    // ==============================

    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses found.");
            return;
        }

        System.out.println("\n==================== EXPENSES ====================\n");

        System.out.printf("%-13s %-16s %-18s %s%n",
                "Date", "Item", "Category", "Price");

        System.out.println("--------------------------------------------------------");

        for (Expense ex : expenses) {
            ex.displayRow();
        }

        System.out.println("--------------------------------------------------------");
    }


    // ==============================
    // SEARCH BY ITEM
    // ==============================

    public void searchByItem(String searchItem) {

        boolean found = false;

        for (Expense ex : expenses) {

            if (ex.getItem().equalsIgnoreCase(searchItem)) {

                if (!found) {

                    System.out.println(
                            "\n==================== SEARCH RESULTS ====================\n");

                    System.out.printf("%-13s %-16s %-18s %s%n",
                            "Date", "Item", "Category", "Price");

                    System.out.println(
                            "--------------------------------------------------------");
                }

                ex.displayRow();

                found = true;
            }
        }

        if (found) {

            System.out.println(
                    "--------------------------------------------------------");

        } else {

            System.out.println("\nNo matching expenses found.");
        }
    }


    // ==============================
    // SEARCH BY CATEGORY
    // ==============================

    public void searchByCategory(String searchCat) {

        boolean found = false;

        for (Expense ex : expenses) {

            if (ex.getCategory().equalsIgnoreCase(searchCat)) {

                if (!found) {

                    System.out.println(
                            "\n==================== SEARCH RESULTS ====================\n");

                    System.out.printf("%-13s %-16s %-18s %s%n",
                            "Date", "Item", "Category", "Price");

                    System.out.println(
                            "--------------------------------------------------------");
                }

                ex.displayRow();

                found = true;
            }
        }

        if (found) {

            System.out.println(
                    "--------------------------------------------------------");

        } else {

            System.out.println("\nNo matching expenses found.");
        }
    }


    // ==============================
    // SEARCH BY DATE
    // ==============================

    public void searchByDate(LocalDate searchDate) {

        boolean found = false;

        for (Expense ex : expenses) {

            if (ex.getDate().equals(searchDate)) {

                if (!found) {

                    System.out.println(
                            "\n==================== SEARCH RESULTS ====================\n");

                    System.out.printf("%-13s %-16s %-18s %s%n",
                            "Date", "Item", "Category", "Price");

                    System.out.println(
                            "--------------------------------------------------------");
                }

                ex.displayRow();

                found = true;
            }
        }

        if (found) {

            System.out.println(
                    "--------------------------------------------------------");

        } else {

            System.out.println("\nNo matching expenses found.");
        }
    }


    // ==============================
    // SET BUDGET
    // ==============================

    public void setBudget(double budget) {
        monthlyBudget = budget;
    }


    // ==============================
    // VIEW BUDGET
    // ==============================

    public void viewBudget() {

        double totalExpenses = 0;

        for (Expense ex : expenses) {

            totalExpenses += ex.getPrice();
        }

        double remainingBudget = monthlyBudget - totalExpenses;

        System.out.println("\n========== BUDGET REVIEW ==========");

        System.out.println("Monthly Budget:   Nu. " + monthlyBudget);
        System.out.println("Total Expenses:   Nu. " + totalExpenses);
        System.out.println("Remaining Budget: Nu. " + remainingBudget);

        if (remainingBudget < 0) {

            System.out.println("\nWARNING: You have exceeded your budget!");

        } else {

            System.out.println("\nYou are within your budget.");
        }
    }
}