import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Taxi_Service taxiService = new Taxi_Service();

        while(true){
            System.out.println("\n1.BookTaxi\n2.Display Taxi Details\n3. Exit");
            System.out.println("Choose an option: ");
            String optionInput = in.nextLine();
            int option;

            try {
                option = Integer.parseInt(optionInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Please enter 1, 2 or 3.");
                continue;
            }

            switch(option) {
                case 1:
                    System.out.print("Customer Id: ");
                    String input = in.nextLine();

                    int custId;

                    try {
                        custId = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Customer ID. Please enter a number.");
                        break;
                    }

                    if (custId <= 0) {
                        System.out.println("Invalid Customer ID. Please enter a positive number.");
                        break;
                    }

                    System.out.print("Pickup Point: ");
                    char pickupPoint = in.next().toUpperCase().charAt(0);

                    System.out.print("Drop Point: ");
                    char dropPoint = in.next().toUpperCase().charAt(0);

                    if (!taxiService.isValidPoint(pickupPoint) || !taxiService.isValidPoint(dropPoint)) {
                        System.out.println("Invalid pickup or drop point. Please enter A to F.");
                        break;
                    }

                    if (pickupPoint == dropPoint) {
                        System.out.println("Pickup and drop points cannot be the same.");
                        break;
                    }

                    in.nextLine();
                    System.out.print("Pickup Time: ");
                    String timeInput = in.nextLine();

                    int pickupTime;

                    try {
                        pickupTime = Integer.parseInt(timeInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Pickup Time. Please enter a number.");
                        break;
                    }

                    if (pickupTime < 0 || pickupTime > 23) {
                        System.out.println("Invalid pickup time. Enter a time between 0 and 23.");
                        break;
                    }

                    taxiService.bookTaxi(custId, pickupPoint, dropPoint, pickupTime);
                    break;

                case 2:
                    taxiService.displayTaxiDetails();
                    break;

                case 3:
                    System.out.print("Exiting...");
                    in.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid option. Please choose 1, 2 or 3.");
            }
        }
    }
}