import java.io.*;
import java.util.*;

public class HotelManager {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public HotelManager() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 5000));
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public String bookRoom(String customer, int roomNo) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo && room.isAvailable()) {

                room.setAvailable(false);

                Booking booking = new Booking(customer, room);

                bookings.add(booking);

                saveBooking(booking);

                return "Booking Successful!\nPayment Received: ₹" +
                        room.getPrice();
            }
        }

        return "Room unavailable.";
    }

    public String cancelBooking(int roomNo) {

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getRoom().getRoomNumber() == roomNo) {

                booking.getRoom().setAvailable(true);

                iterator.remove();

                return "Booking Cancelled!";
            }
        }

        return "No booking found.";
    }

    private void saveBooking(Booking booking) {

        try {

            FileWriter writer =
                    new FileWriter("bookings.txt", true);

            writer.write(booking.toString() + "\n");

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}