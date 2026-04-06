import dao.TrainDAO;
import model.Train;
import service.BookingService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrainDAO trainDAO = new TrainDAO();
        BookingService bookingService = new BookingService();

        while (true) {
            System.out.println("\n1. Search Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();

                    List<Train> trains = trainDAO.getTrains(src, dest);

                    for (Train t : trains) {
                        System.out.println(t.getId() + " - " + t.getName()
                                + " | Seats: " + t.getAvailableSeats());
                    }
                    break;

                case 2:
                    System.out.print("Enter Train ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    bookingService.book(id, name);
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
