import java.util.LinkedList;
import java.util.Queue;

/**
 * =============================================================
 * CLASS - Reservation
 * =============================================================
 * Represents a guest booking request
 * @version 5.1
 */

class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

/**
 * =============================================================
 * CLASS - BookingRequestQueue
 * =============================================================
 * Manages incoming booking requests using FIFO queue
 * @version 5.1
 */

class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add booking request
    public void addRequest(Reservation reservation) {

        requestQueue.add(reservation);

        System.out.println("Booking request received from " + reservation.getGuestName());
    }

    // Display all requests in order
    public void displayQueue() {

        System.out.println("\nCurrent Booking Queue (First-Come-First-Served)\n");

        for (Reservation reservation : requestQueue) {
            reservation.displayReservation();
        }
    }
}

/**
 * =============================================================
 * MAIN CLASS - UseCase5BookingRequestQueue
 * =============================================================
 * Demonstrates booking request handling using Queue (FIFO)
 * @version 5.1
 */

public class U5 {

    public static void main(String[] args) {

        System.out.println("Booking Request Queue System\n");

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Guests submit booking requests
        Reservation r1 = new Reservation("Alice", "Single Room");
        Reservation r2 = new Reservation("Bob", "Double Room");
        Reservation r3 = new Reservation("Charlie", "Suite Room");

        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Display queue
        bookingQueue.displayQueue();
    }
}