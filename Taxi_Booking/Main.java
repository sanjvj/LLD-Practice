import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of taxis
        System.out.print("Enter number of taxis: ");
        int taxiCount = sc.nextInt();
        BookingSystem b = new BookingSystem(taxiCount);

        // Number of customers
        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details for Customer " + i);

            System.out.print("Customer ID: ");
            int id = sc.nextInt();

            System.out.print("Pickup Point: ");
            char pickup = sc.next().charAt(0);

            System.out.print("Drop Point: ");
            char drop = sc.next().charAt(0);

            System.out.print("Pickup Time: ");
            int time = sc.nextInt();

            Customer customer = new Customer(id, pickup, drop, time);
            b.bookTaxi(customer);
        }

        b.displayTaxi();
        sc.close();
    }
}
