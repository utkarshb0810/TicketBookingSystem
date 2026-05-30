package ticketbooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

import ticketbooking.Util.UserServiceUtil;
import ticketbooking.entities.Train;
import ticketbooking.entities.User;
import ticketbooking.services.LoginResult;
import ticketbooking.services.UserBookingService;

public class App {

    public static void main(String[] args) {
        System.out.println("Running Ticket Booking System...");
        Scanner scanner = new Scanner(System.in);
        int option = 0;
        UserBookingService userBookingService;
        try {
            userBookingService = new UserBookingService();
        } catch (Exception e) {
            System.out.println("There is something wrong");
            e.printStackTrace();
            return;
        }
        while (option != 8) {
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Book Ticket");
            System.out.println("4. Search Trains`");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. View Booked Tickets");
            System.out.println("7. Logout");
            System.out.println("8. Exit");
            option = scanner.nextInt();
            switch (option) {
                case 1:
                    // Sign Up
                    System.out.println("Enter the username to signup");
                    String name = scanner.next();
                    System.out.println("Enter the password to signup");
                    String password = scanner.next();
                    User user = new User(name, password, UserServiceUtil.hashPassword(password), new ArrayList<>(),
                            UUID.randomUUID().toString());
                    userBookingService.signUpUser(user);
                    break;
                case 2:
                    // Login
                    System.out.println("Enter the username to login");
                    String loginName = scanner.next();
                    System.out.println("Enter the password to login");
                    String loginPassword = scanner.next();
                    User loginUser = new User(loginName, loginPassword, null, new ArrayList<>(), null);
                    switch (userBookingService.loginUser(loginUser)) {
                        case SUCCESS -> System.out.println("\n>>> Login successful! <<<\n");
                        case USER_NOT_FOUND -> System.err.println(
                                "\n>>> Username not found. Please sign up or login again. <<<\n");
                        case WRONG_PASSWORD -> System.err.println(
                                "\n>>> Incorrect password. Please try again. <<<\n");
                    }
                    System.out.flush();
                    System.err.flush();
                    break;
                case 3:
                    // Book Ticket
                    userBookingService.fetchBooking();
                    break;
                case 4:
                    // Search Trains
                    System.out.println("Enter the source to search trains");
                    String source = scanner.next();
                    System.out.println("Enter the destination to search trains");
                    String destination = scanner.next();
                    List<Train> trains = userBookingService.searchTrains(source, destination);
                    int index = 1;
                    for (Train train : trains) {
                        System.out.println(index + "Train id: " + train.getTrainId());
                        for (Map.Entry<String, String> entry : train.getStationTimes().entrySet()) {
                            System.out.println("Station: " + entry.getKey() + " Time: " + entry.getValue());
                        }
                        index++;
                    }
                    System.out.println("Select the train by typing 1,2,3...");

                    break;
                case 5:
                    // Cancel Ticket
                    System.out.println("Enter the ticket id to cancel");
                    String ticketId = scanner.next();
                    userBookingService.cancelBooking(ticketId);
                    break;
                case 6:
                    // View Booked Tickets
                    userBookingService.fetchBooking();
                    break;
                case 7:
                    // Logout
                    System.out.println("Logging out...");
                    userBookingService.logOut();
                    break;
                case 8:
                    // Exit
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

}