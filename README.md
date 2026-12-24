# Console-Based Taxi Booking System

A Java-based console application that simulates a taxi booking service. The application manages taxi allocation, customer bookings, fare calculation, taxi availability, and earnings.

## Features

- Taxi Booking: Book taxis between predefined locations (A to F).
- Automatic Taxi Allocation: Allocates an available taxi based on pickup location and availability.
- Nearest Taxi Selection: Selects the nearest available taxi when no taxi is present at the pickup point.
- Earnings-Based Tie-Breaking: Prioritizes the taxi with lower total earnings when multiple eligible taxis are equally suitable.
- Fare Calculation: Calculates fares based on travel distance.
- Booking Management: Maintains booking details for each taxi.
- Taxi Details: Displays taxi information, current location, total earnings, and availability.
- Input Validation: Handles invalid customer IDs, locations, pickup times, and menu options.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- IntelliJ IDEA

## Locations and Fare Calculation

The application supports six locations: A, B, C, D, E, and F.

- Distance between consecutive locations: 15 km
- Travel time between consecutive locations: 1 hour
- Minimum fare: ₹100
- Additional fare: ₹10 per km beyond the first 5 km

## How to Run

1. Clone the repository:  `git clone https://github.com/Ambikab-dev/Console_Taxi_Booking.git`
2. Open the project in IntelliJ IDEA.
3. Compile and run `Main.java`.
4. Follow the console menu to book taxis or display taxi details.

## Application Menu

1. Book Taxi
2. Display Taxi Details
3. Exit

## Project Structure

- `Main.java` – Handles user input and application menu.
- `Taxi.java` – Represents taxi details and booking history.
- `Booking.java` – Stores individual booking information.
- `Taxi_Service.java` – Handles taxi allocation, fare calculation, and booking operations.

## Future Improvements

- Add persistent storage using a database.
- Introduce a graphical user interface.
- Support date-based bookings and overnight journeys.

## Author

GitHub: https://github.com/Ambikab-dev
