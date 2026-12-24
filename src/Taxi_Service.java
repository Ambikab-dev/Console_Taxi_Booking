import java.util.ArrayList;
import java.util.List;

public class Taxi_Service {
    private List<Taxi> taxis = new ArrayList<>(); // to store list of taxis registered
    private int bookingCount = 1; //to maintain booking count

    //constant values
    private final char[] POINTS = {'A','B','C','D','E','F'};
    private final int DISTANCE_BETWEEN_POINTS = 15;
    private final int TIME_BETWEEN_POINTS = 60;
    private final int MIN_CHARGEABLE_DISTANCE = 5;
    private final int MIN_CHARGE = 100;
    private final int RATE_PER_KM = 10;

    public Taxi_Service() {
        for (int i = 1; i<=5; i++){
            taxis.add(new Taxi(i));
        }
    }

    public int getDistance(char from, char to){
        int fromDistance = (int) from;
        int toDistance = (int) to;
        return Math.abs(toDistance - fromDistance) * DISTANCE_BETWEEN_POINTS;
    }

    public int getTravelTime(char from, char to){
        int fromDistance = (int) from;
        int toDistance = (int) to;
        return Math.abs(toDistance - fromDistance) * TIME_BETWEEN_POINTS;
    }

    public int calculateFare(int distance){
        if(distance < MIN_CHARGEABLE_DISTANCE){
            return MIN_CHARGE;
        }
        return MIN_CHARGE + (distance - MIN_CHARGEABLE_DISTANCE) * RATE_PER_KM;
    }

    public Taxi findFreeTaxiAtPoint(char point, int pickupTime){
        Taxi tempTaxi = null;
        for(Taxi taxi : taxis){
            if (taxi.getCurrentPoint() == point && taxi.getFreeAfterTime() <= pickupTime){
                if(tempTaxi == null || (taxi.getTotalEarnings() < tempTaxi.getTotalEarnings()))
                    tempTaxi = taxi;
            }
        }
        return tempTaxi;
    }

    public Taxi findNearestFreeTaxi(char point, int pickupTime) {
        int minDistance = Integer.MAX_VALUE;
        List<Taxi> nearByTaxis = new ArrayList<>();

        for (Taxi taxi : taxis) {

            if (taxi.getFreeAfterTime() <= pickupTime) {

                int distance = getDistance(taxi.getCurrentPoint(), point);

                if (distance < minDistance) {
                    minDistance = distance;

                    // Remove previously selected farther taxis
                    nearByTaxis.clear();

                    nearByTaxis.add(taxi);
                }
                else if (distance == minDistance) {
                    nearByTaxis.add(taxi);
                }
            }
        }

        if (nearByTaxis.isEmpty()) {
            return null;
        }

        Taxi bestTaxi = nearByTaxis.get(0);

        for (Taxi t : nearByTaxis) {
            if (t.getTotalEarnings() < bestTaxi.getTotalEarnings()) {
                bestTaxi = t;
            }
        }

        return bestTaxi;
    }


    public boolean bookTaxi(int customerId,char pickupPoint, char dropPoint, int pickupTime) {

        if (customerId <= 0 || !isValidPoint(pickupPoint)
                || !isValidPoint(dropPoint)
                || pickupPoint == dropPoint
                || pickupTime < 0 || pickupTime > 23) {

            System.out.println("Invalid booking details.");
            return false;
        }

        Taxi allocatedTaxi = findFreeTaxiAtPoint(pickupPoint, pickupTime);
        if (allocatedTaxi == null) {
            allocatedTaxi = findNearestFreeTaxi(pickupPoint, pickupTime);
        }
        if (allocatedTaxi == null) {
            System.out.println("Booking Rejected! No taxis available at the moment...");
            return false;
        }

        int distance = getDistance(pickupPoint, dropPoint);
        int fare = calculateFare(distance);
        int travelTime = getTravelTime(pickupPoint, dropPoint);
        int dropTime = pickupTime + (travelTime / 60);

        Booking booking = new Booking(bookingCount++, customerId, pickupPoint, dropPoint, pickupTime, dropTime, fare);

        allocatedTaxi.getBookings().add(booking);
        allocatedTaxi.addEarnings(fare);
        allocatedTaxi.setCurrentPoint(dropPoint);
        allocatedTaxi.setFreeAfterTime(dropTime);

        System.out.println("Taxi" + allocatedTaxi.getTaxiId() + " is allocated");
        return true;
        }

        public void displayTaxiDetails(){
            for(Taxi taxi : taxis){
                System.out.println(taxi);
            }
        }

        public boolean isValidPoint(char point) {
            for (char p : POINTS) {
                 if (p == point) {
                     return true;
                 }
            }
            return false;
        }
}
