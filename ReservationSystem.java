import java.util.ArrayList;

public class ReservationSystem {

    ArrayList<HotelRoom> rooms = new ArrayList<>();

    public ReservationSystem() {
        rooms.add(new HotelRoom(101));
        rooms.add(new HotelRoom(102));
        rooms.add(new HotelRoom(103));
    }

    public void viewRooms() {
        System.out.println("\nAvailable Rooms:");

        for (HotelRoom room : rooms) {
            if (!room.isBooked) {
                System.out.println("Room " + room.roomNumber);
            }
        }
    }

    public void bookRoom(int roomNumber) {

        for (HotelRoom room : rooms) {
            if (room.roomNumber == roomNumber) {

                if (!room.isBooked) {
                    room.isBooked = true;
                    System.out.println("Room Booked Successfully!");
                } else {
                    System.out.println("Room Already Booked!");
                }
                return;
            }
        }

        System.out.println("Room Not Found!");
    }

    public void cancelReservation(int roomNumber) {

        for (HotelRoom room : rooms) {
            if (room.roomNumber == roomNumber) {

                if (room.isBooked) {
                    room.isBooked = false;
                    System.out.println("Reservation Cancelled!");
                } else {
                    System.out.println("Room is not booked.");
                }
                return;
            }
        }

        System.out.println("Room Not Found!");
    }

    public void viewBookedRooms() {

        System.out.println("\nBooked Rooms:");

        for (HotelRoom room : rooms) {
            if (room.isBooked) {
                System.out.println("Room " + room.roomNumber);
            }
        }
    }
}
