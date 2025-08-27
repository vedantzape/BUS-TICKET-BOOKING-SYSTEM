public class Reservation {
    private int reservationId;
    private String passengerName;
    private String busNumber;
    private int seatNumber;
    private String travelDate;

    // Constructors
    public Reservation() {}

    public Reservation(String passengerName, String busNumber, int seatNumber, String travelDate) {
        this.passengerName = passengerName;
        this.busNumber = busNumber;
        this.seatNumber = seatNumber;
        this.travelDate = travelDate;
    }

    // Getters and Setters
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }
}

