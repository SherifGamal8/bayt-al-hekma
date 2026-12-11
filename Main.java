import java.util.Scanner;

public class Main {
    // one scanner and one library for the whole program
    static Scanner input = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            printMenu();
            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    registerMember();
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowItem();
                    break;
                case 6:
                    returnItem();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, please choose from the menu.");
            }
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== Bayt Al Hekma Library =====");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    // reads a whole number, returns Integer.MIN_VALUE if the user typed something else
    static int readInt(String message) {
        System.out.print(message);
        String line = input.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    static void addItem() {
        System.out.println("1. Book  2. Magazine  3. DVD");
        int type = readInt("Choose item type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        int id = readInt("Item ID: ");
        if (id <= 0) {
            System.out.println("The ID must be a positive number.");
            return;
        }
        String title = readText("Title: ");
        if (title.isEmpty()) {
            System.out.println("The title cannot be blank.");
            return;
        }

        // each type asks for its own extra value
        LibraryItem item;
        if (type == 1) {
            String author = readText("Author: ");
            if (author.isEmpty()) {
                System.out.println("The author cannot be blank.");
                return;
            }
            item = new Book(id, title, author);
        } else if (type == 2) {
            int issue = readInt("Issue number: ");
            if (issue <= 0) {
                System.out.println("The issue number must be a positive number.");
                return;
            }
            item = new Magazine(id, title, issue);
        } else {
            int minutes = readInt("Duration in minutes: ");
            if (minutes <= 0) {
                System.out.println("The duration must be a positive number.");
                return;
            }
            item = new DVD(id, title, minutes);
        }

        if (library.addItem(item)) {
            System.out.println("Item added: " + item.getSummary());
        }
    }

    static void registerMember() {
        System.out.println("1. Student  2. Teacher");
        int type = readInt("Choose member type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid member type.");
            return;
        }

        int id = readInt("Membership ID: ");
        if (id <= 0) {
            System.out.println("The ID must be a positive number.");
            return;
        }
        String name = readText("Name: ");
        if (name.isEmpty()) {
            System.out.println("The name cannot be blank.");
            return;
        }

        Member member;
        if (type == 1) { // student
            int grade = readInt("Grade (1-12): ");
            if (grade < 1 || grade > 12) {
                System.out.println("The grade must be a number from 1 to 12.");
                return;
            }
            member = new Student(id, name, grade);
        } else {
            String department = readText("Department: ");
            if (department.isEmpty()) {
                System.out.println("The department cannot be blank.");
                return;
            }
            member = new Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered: " + member.getSummary());
        }
    }

    static void borrowItem() {
        int memberId = readInt("Member ID: ");
        int itemId = readInt("Item ID: ");
        if (memberId == Integer.MIN_VALUE || itemId == Integer.MIN_VALUE) {
            System.out.println("IDs must be whole numbers.");
            return;
        }
        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item " + itemId + " was borrowed by member " + memberId + ".");
        }
    }

    static void returnItem() {
        int memberId = readInt("Member ID: ");
        int itemId = readInt("Item ID: ");
        int daysLate = readInt("Days late (0 if on time): ");
        if (memberId == Integer.MIN_VALUE || itemId == Integer.MIN_VALUE || daysLate == Integer.MIN_VALUE) {
            System.out.println("IDs and late days must be whole numbers.");
            return;
        }
        double fee = library.returnItem(memberId, itemId, daysLate);
        // -1 means the return failed so no fee is shown
        if (fee >= 0) {
            System.out.println("Item returned. Late fee: EGP " + String.format("%.2f", fee));
        }
    }
}
