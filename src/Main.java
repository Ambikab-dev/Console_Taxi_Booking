import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Taxi_Service taxiService = new Taxi_Service();

        while(true){
            System.out.println("\n1.BookTaxi\n2.Display Taxi Details\n3. Exit");
            System.out.println("Choose an option: ");
            int option =in.nextInt();
            in.nextLine();

            switch(option) {
                case 1:
                    System.out.print("Customer Id: ");
                    int custId = in.nextInt();

                    System.out.print("Pickup Point: ");
                    char pickupPoint = in.next().toUpperCase().charAt(0);

                    System.out.print("Drop Point: ");
                    char dropPoint = in.next().toUpperCase().charAt(0);

                    System.out.print("Pickup Time: ");
                    int pickupTime = in.nextInt();

                    taxiService.bookTaxi(custId, pickupPoint, dropPoint, pickupTime);
                    break;

                case 2:
                    taxiService.displayTaxiDetails();
                    break;

                case 3:
                    System.out.print("Exiting...");
                    System.exit(0);
            }
        }
    }
}