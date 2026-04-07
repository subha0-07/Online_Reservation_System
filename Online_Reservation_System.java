import java.util.*;

class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static String username = "admin";
    static String password = "1234";

    static String name, trainNo, trainName, classType, date, from, to;
    static int pnr = 1001;
    static boolean isBooked = false;

    public static void login() {
        System.out.println("===== LOGIN =====");
        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful\n");
            menu();
        } else {
            System.out.println("Invalid Login!");
        }
    }

    public static void reservation() {
        System.out.println("===== RESERVATION =====");

        System.out.print("Enter Name: ");
        name = sc.next();

        System.out.print("Enter Train Number: ");
        trainNo = sc.next();

        // Auto train name
        if (trainNo.equals("123")) {
            trainName = "Express";
        } else {
            trainName = "Superfast";
        }

        System.out.println("Train Name: " + trainName);

        System.out.print("Enter Class Type: ");
        classType = sc.next();

        System.out.print("Enter Date of Journey: ");
        date = sc.next();

        System.out.print("From: ");
        from = sc.next();

        System.out.print("To: ");
        to = sc.next();

        isBooked = true;

        System.out.println("Reservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
    }

    public static void cancellation() {
        if (!isBooked) {
            System.out.println("No Booking Found!");
            return;
        }

        System.out.println("===== CANCELLATION =====");
        System.out.print("Enter PNR Number: ");
        int inputPnr = sc.nextInt();

        if (inputPnr == pnr) {
            System.out.println("Booking Found:");
            System.out.println("Name: " + name);
            System.out.println("Train: " + trainName);
            System.out.println("From: " + from + " To: " + to);

            System.out.print("Confirm Cancellation (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                isBooked = false;
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
    }

    public static void menu() {
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 3);
    }

    public static void main(String[] args) {
        login();
    }
}