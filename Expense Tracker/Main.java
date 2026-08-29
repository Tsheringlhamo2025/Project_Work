import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ExpenseManager manager = new ExpenseManager();


    // =========================================
    // MAIN MENU
    // =========================================

    public static void showMainMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       SAVE MONEY AND INVEST");
            System.out.println("================================");

            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search Expenses");
            System.out.println("4. Budget Review");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    searchExpenses();
                    break;

                case 4:
                    budgetReview();
                    break;

                case 5:
                    System.out.println("\nThank you for using Expense Tracker!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 5);
    }


    // =========================================
    // ADD EXPENSE
    // =========================================

    public static void addExpense() {

        int option;

        do {

            scanner.nextLine();

            System.out.print("\nEnter item: ");
            String item = scanner.nextLine();

            System.out.print("Enter Price: ");
            double price = scanner.nextDouble();


            // Category
            System.out.println("\nSelect Category:");
            System.out.println("1. Food");
            System.out.println("2. Transport");
            System.out.println("3. Shopping");
            System.out.println("4. Entertainment");
            System.out.println("5. Other");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            String category;

            switch (choice) {

                case 1:
                    category = "Food";
                    break;

                case 2:
                    category = "Transport";
                    break;

                case 3:
                    category = "Shopping";
                    break;

                case 4:
                    category = "Entertainment";
                    break;

                case 5:
                    category = "Other";
                    break;

                default:
                    category = "Invalid";
                    break;
            }


            // Create Expense object
            Expense ex = new Expense(item, category, price);

            // Store expense
            manager.addExpense(ex);

            // Display added expense
            ex.displayExpense();


            // Add another or return
            System.out.println("\n1. Add another Expense");
            System.out.println("2. Back to Main Menu");

            System.out.print("Enter choice: ");

            option = scanner.nextInt();

        } while (option == 1);
    }


    // =========================================
    // SEARCH EXPENSES
    // =========================================

    public static void searchExpenses() {

        System.out.println("\n========== SEARCH EXPENSES ==========");

        System.out.println("1. Search by Item");
        System.out.println("2. Search by Category");
        System.out.println("3. Search by Date");
        System.out.println("4. Back to Main Menu");

        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();


        switch (choice) {

            // -------------------------
            // SEARCH BY ITEM
            // -------------------------

            case 1:

                scanner.nextLine();

                System.out.print("Enter item: ");

                String searchItem = scanner.nextLine();

                manager.searchByItem(searchItem);

                break;


            // -------------------------
            // SEARCH BY CATEGORY
            // -------------------------

            case 2:

                System.out.println("\nSelect Category:");

                System.out.println("1. Food");
                System.out.println("2. Transport");
                System.out.println("3. Shopping");
                System.out.println("4. Entertainment");
                System.out.println("5. Other");

                System.out.print("Enter choice: ");

                int categoryChoice = scanner.nextInt();

                String searchCat;

                switch (categoryChoice) {

                    case 1:
                        searchCat = "Food";
                        break;

                    case 2:
                        searchCat = "Transport";
                        break;

                    case 3:
                        searchCat = "Shopping";
                        break;

                    case 4:
                        searchCat = "Entertainment";
                        break;

                    case 5:
                        searchCat = "Other";
                        break;

                    default:
                        searchCat = "Invalid";
                        break;
                }

                manager.searchByCategory(searchCat);

                break;


            // -------------------------
            // SEARCH BY DATE
            // -------------------------

            case 3:

                System.out.print(
                        "Enter date (YYYY-MM-DD): ");

                String inputDate = scanner.next();

                LocalDate searchDate =
                        LocalDate.parse(inputDate);

                manager.searchByDate(searchDate);

                break;


            // -------------------------
            // BACK
            // -------------------------

            case 4:

                break;


            default:

                System.out.println("Invalid choice.");
        }
    }


    // =========================================
    // BUDGET REVIEW
    // =========================================

    public static void budgetReview() {

        int choice;

        do {

            System.out.println("\n========== BUDGET REVIEW ==========");

            System.out.println("1. Set Monthly Budget");
            System.out.println("2. View Budget");
            System.out.println("3. Back to Main Menu");

            System.out.print("Enter choice: ");

            choice = scanner.nextInt();


            switch (choice) {

                // -------------------------
                // SET BUDGET
                // -------------------------

                case 1:

                    System.out.print(
                            "Enter monthly budget: ");

                    double budget = scanner.nextDouble();

                    manager.setBudget(budget);

                    System.out.println(
                            "Budget saved successfully.");

                    break;


                // -------------------------
                // VIEW BUDGET
                // -------------------------

                case 2:

                    manager.viewBudget();

                    break;


                // -------------------------
                // BACK
                // -------------------------

                case 3:

                    break;


                default:

                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 3);
    }


    // =========================================
    // PROGRAM START
    // =========================================

    public static void main(String[] args) {

        showMainMenu();

        scanner.close();
    }
}