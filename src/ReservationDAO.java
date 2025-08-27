import java.sql.*;
import java.util.*;

public class ReservationDAO {

    // 1. Book a Seat
    public void bookSeat(Reservation r) {
        String sql = "INSERT INTO reservations(passenger_name, bus_number, seat_number, travel_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, r.getPassengerName());
            stmt.setString(2, r.getBusNumber());
            stmt.setInt(3, r.getSeatNumber());
            stmt.setString(4, r.getTravelDate());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Seat booked successfully!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 2. View Reservation
    public void viewReservation(int id) {
        String sql = "SELECT * FROM reservations WHERE reservation_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("Reservation ID: " + rs.getInt("reservation_id"));
                System.out.println("Passenger Name: " + rs.getString("passenger_name"));
                System.out.println("Bus Number: " + rs.getString("bus_number"));
                System.out.println("Seat Number: " + rs.getInt("seat_number"));
                System.out.println("Travel Date: " + rs.getString("travel_date"));
                System.out.println("Booking Time: " + rs.getTimestamp("booking_time"));
            } else {
                System.out.println("❌ Reservation not found.");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 3. Edit Reservation
    public void editReservation(int id, String newName, int newSeat, String newDate) {
        String sql = "UPDATE reservations SET passenger_name=?, seat_number=?, travel_date=? WHERE reservation_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newName);
            stmt.setInt(2, newSeat);
            stmt.setString(3, newDate);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Reservation updated successfully!");
            } else {
                System.out.println("❌ Reservation not found.");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 4. Print Ticket
    public void printTicket(int id) {
        String sql = "SELECT * FROM reservations WHERE reservation_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("=================================");
                System.out.println("         BUS TICKET              ");
                System.out.println("=================================");
                System.out.println("Reservation ID: " + rs.getInt("reservation_id"));
                System.out.println("Passenger Name: " + rs.getString("passenger_name"));
                System.out.println("Bus Number: " + rs.getString("bus_number"));
                System.out.println("Seat Number: " + rs.getInt("seat_number"));
                System.out.println("Travel Date: " + rs.getString("travel_date"));
                System.out.println("Booking Time: " + rs.getTimestamp("booking_time"));
                System.out.println("=================================");
            } else {
                System.out.println("❌ Ticket not found.");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
