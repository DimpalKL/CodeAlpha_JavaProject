import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Hotel {

    ArrayList<Room> rooms =
            new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101,
                "Standard"));

        rooms.add(new Room(102,
                "Deluxe"));

        rooms.add(new Room(103,
                "Suite"));
    }

    public void showRooms() {

        System.out.println(
                "\nAvailable Rooms");

        for(Room r : rooms) {

            if(r.available) {

                System.out.println(
                        "Room: "
                                + r.roomNumber
                                + " | "
                                + r.category);
            }
        }
    }

    public void bookRoom(
            String customer,
            int roomNo) {

        for(Room r : rooms) {

            if(r.roomNumber == roomNo
                    && r.available) {

                r.available = false;

                System.out.println(
                        "Payment Successful");

                System.out.println(
                        "Booking Confirmed");

                saveBooking(
                        customer,
                        roomNo);

                return;
            }
        }

        System.out.println(
                "Room Not Available");
    }

    public void cancelBooking(
            int roomNo) {

        for(Room r : rooms) {

            if(r.roomNumber == roomNo) {

                r.available = true;

                System.out.println(
                        "Booking Cancelled");

                return;
            }
        }
    }

    public void saveBooking(
            String customer,
            int roomNo) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "bookings.txt",
                            true);

            fw.write(
                    customer
                            + " - Room "
                            + roomNo
                            + "\n");

            fw.close();

        } catch(IOException e) {

            System.out.println(
                    "File Error");
        }
    }
}