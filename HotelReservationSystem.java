import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

class Booking {
    String customerName;
    int roomNumber;
    String category;
    double amount;

    Booking(String customerName, int roomNumber, String category, double amount) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return customerName + "," + roomNumber + "," + category + "," + amount;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        addRooms();
        loadBookings();

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    saveBookings();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void addRooms() {

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));

        rooms.add(new Room(201, "Deluxe", 4000));
        rooms.add(new Room(202, "Deluxe", 4000));

        rooms.add(new Room(301, "Suite", 7000));
    }

    static void viewRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room r : rooms) {

            System.out.println(
                    "Room No: " + r.roomNumber +
                    " | Category: " + r.category +
                    " | Price: " + r.price +
                    " | Status: " + (r.isBooked ? "Booked" : "Available")
            );
        }
    }

    static void bookRoom() {

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room number to book: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNumber == roomNo) {

                if (!r.isBooked) {

                    r.isBooked = true;

                    System.out.println("Processing Payment of Rs." + r.price + "...");
                    System.out.println("Payment Successful!");

                    Booking booking = new Booking(name, r.roomNumber, r.category, r.price);

                    bookings.add(booking);

                    System.out.println("Room Booked Successfully!");

                    return;

                } else {

                    System.out.println("Room Already Booked!");
                    return;
                }
            }
        }

        System.out.println("Room Not Found!");
    }

    static void cancelReservation() {

        System.out.print("Enter room number to cancel booking: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNumber == roomNo && r.isBooked) {

                r.isBooked = false;

                bookings.removeIf(b -> b.roomNumber == roomNo);

                System.out.println("Reservation Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Booking Not Found!");
    }

    static void viewBookings() {

        System.out.println("\n===== BOOKING DETAILS =====");

        if (bookings.isEmpty()) {

            System.out.println("No Bookings Found!");
            return;
        }

        for (Booking b : bookings) {

            System.out.println(
                    "Customer: " + b.customerName +
                    " | Room No: " + b.roomNumber +
                    " | Category: " + b.category +
                    " | Paid: Rs." + b.amount
            );
        }
    }

    static void saveBookings() {

        try {

            FileWriter fw = new FileWriter("bookings.txt");

            for (Booking b : bookings) {

                fw.write(b.toString() + "\n");
            }

            fw.close();

        } catch (IOException e) {

            System.out.println("Error Saving Bookings!");
        }
    }

    static void loadBookings() {

        try {

            File file = new File("bookings.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int roomNo = Integer.parseInt(data[1]);
                String category = data[2];
                double amount = Double.parseDouble(data[3]);

                bookings.add(new Booking(name, roomNo, category, amount));

                for (Room r : rooms) {

                    if (r.roomNumber == roomNo) {
                        r.isBooked = true;
                    }
                }
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error Loading Bookings!");
        }
    }
}