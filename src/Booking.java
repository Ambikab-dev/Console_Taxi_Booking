public class Booking {
    private int bookingId;
    private int customerId;
    private char fromPoint;
    private char toPoint;
    private int pickupTime;
    private int dropTime;
    private int amount;

    public Booking(int bookingId, int customerId, char fromPoint, char toPoint, int pickupTime, int dropTime, int amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.fromPoint = fromPoint;
        this.toPoint = toPoint;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.amount = amount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public char getFromPoint() {
        return fromPoint;
    }

    public void setFromPoint(char fromPoint) {
        this.fromPoint = fromPoint;
    }

    public char getToPoint() {
        return toPoint;
    }

    public void setToPoint(char toPoint) {
        this.toPoint = toPoint;
    }

    public int getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(int pickupTime) {
        this.pickupTime = pickupTime;
    }

    public int getDropTime() {
        return dropTime;
    }

    public void setDropTime(int dropTime) {
        this.dropTime = dropTime;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
                ", Customer ID: " + customerId +
                ", From: " + fromPoint +
                ", To: " + toPoint +
                ", Pickup Time: " + pickupTime +
                ", Drop Time: " + dropTime +
                ", Amount: Rs." + amount;
    }
}
