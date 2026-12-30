package project2;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

class Transaction {
    int id;
    double amount;
    String category;
    String type;
    String note;
    LocalDate date;

    public Transaction(int id, double amount, String category, String type, String note) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.note = note;
        this.date = LocalDate.now();
    }

    public String toString() {
        return id + "," + amount + "," + category + "," + type + "," + note + "," + date;
    }

    public static Transaction fromString(String line) {
        String[] p = line.split(",", 6);
        Transaction t = new Transaction(
                Integer.parseInt(p[0]),
                Double.parseDouble(p[1]),
                p[2],
                p[3],
                p[4]
        );
        t.date = LocalDate.parse(p[5]);
        return t;
    }
}

public class FinanceManager {

    static List<Transaction> list = new ArrayList<>();
    static int idCounter = 1;
    static double budget = 0;
    static final String FILE = "data.txt";

    public static void addTransaction(double amount, String category, String type, String note) {
        Transaction t = new Transaction(idCounter++, amount, category, type, note);
        list.add(t);
        save();
    }

    public static Transaction findById(int id) {
        for (Transaction t : list) {
            if (t.id == id) return t;
        }
        return null;
    }

    public static boolean deleteTransaction(int id) {
        Iterator<Transaction> it = list.iterator();
        while (it.hasNext()) {
            Transaction t = it.next();
            if (t.id == id) {
                it.remove();
                save();
                return true;
            }
        }
        return false;
    }

    public static boolean editTransaction(int id, double amount, String category, String note) {
        Transaction t = findById(id);
        if (t == null) return false;

        t.amount = amount;
        t.category = category;
        t.note = note;
        save();
        return true;
    }

    public static double getBalance() {
        double income = 0, expense = 0;

        for (Transaction t : list) {
            if (t.type.equals("income")) income += t.amount;
            else expense += t.amount;
        }
        return income - expense;
    }

    public static void viewAll() {
        if (list.isEmpty()) {
            System.out.println("No financial activity recorded.");
            return;
        }

        for (Transaction t : list) {
            System.out.println("ID: " + t.id +
                    " | ₹" + t.amount +
                    " | " + t.category +
                    " | " + t.type +
                    " | Note: " + t.note +
                    " | Date: " + t.date);
        }
    }

    public static void search(String keyword) {
        boolean found = false;

        for (Transaction t : list) {
            if (t.note.toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println("ID: " + t.id +
                        " | ₹" + t.amount +
                        " | Category: " + t.category +
                        " | Type: " + t.type +
                        " | Note: " + t.note +
                        " | Date: " + t.date);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching behavioral records found.");
        }
    }

    public static void report() {
        double income = 0, expense = 0;

        Map<String, Double> categoryMap = new HashMap<>();

        for (Transaction t : list) {
            if (t.type.equals("income")) {
                income += t.amount;
            } else {
                expense += t.amount;
                categoryMap.put(t.category,
                        categoryMap.getOrDefault(t.category, 0.0) + t.amount);
            }
        }

        System.out.println("\n===== BEHAVIOR ANALYSIS REPORT =====");
        System.out.println("Total Income: ₹" + income);
        System.out.println("Total Expense: ₹" + expense);

        double savings = income - expense;
        System.out.println("Savings: ₹" + savings);

        System.out.println("\n===== FINANCIAL BEHAVIOR INSIGHTS =====");

        if (expense > income) {
            System.out.println("⚠ Your spending is unsustainable.");
        } else if (expense > 0.7 * income) {
            System.out.println("⚠ You are spending aggressively.");
        } else {
            System.out.println("✔ You are managing finances well.");
        }

        if (budget > 0 && expense > budget) {
            System.out.println("⚠ Budget threshold exceeded.");
        }

        double weekend = 0, weekday = 0;

        for (Transaction t : list) {
            if (t.type.equals("expense")) {
                switch (t.date.getDayOfWeek()) {
                    case SATURDAY:
                    case SUNDAY:
                        weekend += t.amount;
                        break;
                    default:
                        weekday += t.amount;
                }
            }
        }

        if (weekend > weekday) {
            System.out.println("⚠ Higher spending observed on weekends.");
        }

        Set<LocalDate> days = new HashSet<>();

        for (Transaction t : list) {
            if (t.type.equals("expense")) {
                days.add(t.date);
            }
        }

        if (!days.isEmpty()) {
            double avg = expense / days.size();
            System.out.println("📊 Average daily expense: ₹" + avg);
        }

        Transaction maxT = null;

        for (Transaction t : list) {
            if (t.type.equals("expense")) {
                if (maxT == null || t.amount > maxT.amount) {
                    maxT = t;
                }
            }
        }

        if (maxT != null) {
            System.out.println("⚠ Highest expense: ₹" + maxT.amount +
                    " on " + maxT.category +
                    " (" + maxT.note + ")");
        }
    }

    public static void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Transaction t : list) pw.println(t);
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public static void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;

            while ((line = br.readLine()) != null) {
                Transaction t = Transaction.fromString(line);
                list.add(t);
                idCounter = Math.max(idCounter, t.id + 1);
            }
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }

    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double val = sc.nextDouble();
                sc.nextLine();
                return val;
            }
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        load();

        while (true) {
            System.out.println("\n===== PERSONAL FINANCIAL BEHAVIOR ANALYZER =====");
            System.out.println("1. Record Income");
            System.out.println("2. Record Expense");
            System.out.println("3. View Balance Status");
            System.out.println("4. View Financial Activity Log");
            System.out.println("5. Search Transaction Notes");
            System.out.println("6. Behavior Analysis Report");
            System.out.println("7. Set Budget Threshold");
            System.out.println("8. Edit Transaction");
            System.out.println("9. Delete Transaction");
            System.out.println("10. Exit");

            int ch = readInt(sc, "Enter choice: ");

            switch (ch) {
                case 1:
                    double inc = readDouble(sc, "Amount: ");
                    System.out.print("Note: ");
                    String note1 = sc.nextLine();
                    addTransaction(inc, "Income", "income", note1);
                    break;

                case 2:
                    double exp = readDouble(sc, "Amount: ");
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Note: ");
                    String note2 = sc.nextLine();
                    addTransaction(exp, cat, "expense", note2);
                    break;

                case 3:
                    System.out.println("Balance: ₹" + getBalance());
                    break;

                case 4:
                    viewAll();
                    break;

                case 5:
                    System.out.print("Enter keyword: ");
                    search(sc.nextLine());
                    break;

                case 6:
                    report();
                    break;

                case 7:
                    budget = readDouble(sc, "Enter budget: ");
                    break;

                case 8:
                    int editId = readInt(sc, "Enter transaction ID to edit: ");
                    Transaction target = findById(editId);

                    if (target == null) {
                        System.out.println("Transaction not found.");
                        break;
                    }

                    double newAmount = readDouble(sc, "New amount: ");
                    System.out.print("New category: ");
                    String newCategory = sc.nextLine();
                    System.out.print("New note: ");
                    String newNote = sc.nextLine();

                    if (editTransaction(editId, newAmount, newCategory, newNote)) {
                        System.out.println("Transaction updated successfully.");
                    } else {
                        System.out.println("Update failed.");
                    }
                    break;

                case 9:
                    int deleteId = readInt(sc, "Enter transaction ID to delete: ");

                    if (deleteTransaction(deleteId)) {
                        System.out.println("Transaction deleted successfully.");
                    } else {
                        System.out.println("Transaction not found.");
                    }
                    break;

                case 10:
                    System.out.println("Exiting. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}