import java.util.Scanner;

public class BusBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationDAO dao = new ReservationDAO();

        try {
            while (true) {
                System.out.println("\n=== BUS TICKET BOOKING SYSTEM ===");
                System.out.println("1. Book a Seat");
                System.out.println("2. View Reservation");
                System.out.println("3. Edit Reservation");
                System.out.println("4. Print Ticket");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter Passenger Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Bus Number: ");
                        String bus = sc.nextLine();
                        System.out.print("Enter Seat Number: ");
                        int seat = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Travel Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        Reservation r = new Reservation(name, bus, seat, date);
                        dao.bookSeat(r);
                        break;

                    case 2:
                        System.out.print("Enter Reservation ID: ");
                        int id = sc.nextInt();
                        dao.viewReservation(id);
                        break;

                    case 3:
                        System.out.print("Enter Reservation ID to Edit: ");
                        int editId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Passenger Name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter New Seat Number: ");
                        int newSeat = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Travel Date (YYYY-MM-DD): ");
                        String newDate = sc.nextLine();

                        dao.editReservation(editId, newName, newSeat, newDate);
                        break;

                    case 4:
                        System.out.print("Enter Reservation ID: ");
                        int ticketId = sc.nextInt();
                        dao.printTicket(ticketId);
                        break;

                    case 5:
                        System.out.println("🚍 Exiting... Thank you!");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("❌ Invalid choice, try again.");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
