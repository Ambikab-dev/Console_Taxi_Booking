import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentPoint;
    private int totalEarnings;
    private List<Booking> bookings;
    private int freeAfterTime;

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentPoint = 'A';
        this.totalEarnings = 0;
        this.bookings = new ArrayList<>();
        this.freeAfterTime = 0;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public char getCurrentPoint() {
        return currentPoint;
    }

    public void setCurrentPoint(char currentPoint) {
        this.currentPoint = currentPoint;
    }

    public int getTotalEarnings() {
        return totalEarnings;
    }

    public void addEarnings(int Earnings) {
        this.totalEarnings += Earnings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public int getFreeAfterTime() {
        return freeAfterTime;
    }

    public void setFreeAfterTime(int freeAfterTime) {
        this.freeAfterTime = freeAfterTime;
    }

    @Override
    public String toString() {
        return "Taxi ID: " + taxiId +
                ", Current Point: " + currentPoint +
                ", Total Earnings: " + totalEarnings +
                ", Free After Time: " + freeAfterTime;
    }
}
