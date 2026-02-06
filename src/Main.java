import java.io.*;
import java.util.*;

// Room Class
class Room implements Serializable {
	int roomNumber;
	String category;
	double price;
	boolean isBooked;

	public Room(int roomNumber, String category, double price) {
		this.roomNumber = roomNumber;
		this.category = category;
		this.price = price;
		this.isBooked = false;
	}
}

// Reservation Class
class Reservation implements Serializable {
	String customerName;
	int roomNumber;
	String category;
	double amountPaid;

	public Reservation(String customerName, int roomNumber, String category, double amountPaid) {
		this.customerName = customerName;
		this.roomNumber = roomNumber;
		this.category = category;
		this.amountPaid = amountPaid;
	}
}

// Main System Class
public class Main {

	static ArrayList<Room> rooms = new ArrayList<>();
	static ArrayList<Reservation> reservations = new ArrayList<>();

	static final String ROOM_FILE = "rooms.dat";
	static final String RES_FILE = "reservations.dat";

	public static void main(String[] args) {
		loadData();
		initializeRooms();

		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
			System.out.println("1. View Available Rooms");
			System.out.println("2. Book Room");
			System.out.println("3. Cancel Reservation");
			System.out.println("4. View My Bookings");
			System.out.println("5. Exit");
			System.out.print("Enter Choice: ");
			choice = sc.nextInt();

			switch (choice) {
				case 1:
					viewRooms();
					break;
				case 2:
					bookRoom(sc);
					break;
				case 3:
					cancelReservation(sc);
					break;
				case 4:
					viewBookings();
					break;
				case 5:
					saveData();
					System.out.println("Thank You for Using Our System!");
					break;
				default:
					System.out.println("Invalid Choice!");
			}
		} while (choice != 5);
	}

	// Initialize Default Rooms
	static void initializeRooms() {
		if (rooms.size() == 0) {
			rooms.add(new Room(101, "Standard", 1500));
			rooms.add(new Room(102, "Standard", 1500));
			rooms.add(new Room(201, "Deluxe", 2500));
			rooms.add(new Room(202, "Deluxe", 2500));
			rooms.add(new Room(301, "Suite", 4000));
		}
	}

	// View Rooms
	static void viewRooms() {
		System.out.println("\nAvailable Rooms:");
		System.out.println("Room No\tCategory\tPrice\tStatus");

		for (Room r : rooms) {
			String status = r.isBooked ? "Booked" : "Available";
			System.out.println(r.roomNumber + "\t" + r.category + "\t" + r.price + "\t" + status);
		}
	}

	// Book Room
	static void bookRoom(Scanner sc) {
		System.out.print("Enter Your Name: ");
		sc.nextLine();
		String name = sc.nextLine();

		viewRooms();

		System.out.print("Enter Room Number to Book: ");
		int roomNo = sc.nextInt();

		for (Room r : rooms) {
			if (r.roomNumber == roomNo && !r.isBooked) {

				System.out.println("Room Price: Rs. " + r.price);
				System.out.print("Confirm Payment (yes/no): ");
				String pay = sc.next();

				if (pay.equalsIgnoreCase("yes")) {
					r.isBooked = true;

					Reservation res = new Reservation(name, r.roomNumber, r.category, r.price);
					reservations.add(res);

					System.out.println("Booking Successful!");
					return;
				} else {
					System.out.println("Payment Cancelled.");
					return;
				}
			}
		}

		System.out.println("Room Not Available!");
	}

	// Cancel Reservation
	static void cancelReservation(Scanner sc) {
		System.out.print("Enter Your Name: ");
		sc.nextLine();
		String name = sc.nextLine();

		Iterator<Reservation> it = reservations.iterator();
		boolean found = false;

		while (it.hasNext()) {
			Reservation r = it.next();

			if (r.customerName.equalsIgnoreCase(name)) {
				it.remove();

				for (Room room : rooms) {
					if (room.roomNumber == r.roomNumber) {
						room.isBooked = false;
						break;
					}
				}

				System.out.println("Reservation Cancelled for Room: " + r.roomNumber);
				found = true;
			}
		}

		if (!found) {
			System.out.println("No Reservation Found!");
		}
	}

	// View Bookings
	static void viewBookings() {
		if (reservations.size() == 0) {
			System.out.println("No Bookings Yet.");
			return;
		}

		System.out.println("\nYour Bookings:");
		System.out.println("Name\tRoom\tCategory\tAmount");

		for (Reservation r : reservations) {
			System.out.println(r.customerName + "\t" + r.roomNumber + "\t" + r.category + "\t" + r.amountPaid);
		}
	}

	// Save Data
	static void saveData() {
		try {
			ObjectOutputStream oos1 = new ObjectOutputStream(new FileOutputStream(ROOM_FILE));
			oos1.writeObject(rooms);
			oos1.close();

			ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream(RES_FILE));
			oos2.writeObject(reservations);
			oos2.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Load Data
	static void loadData() {
		try {
			ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream(ROOM_FILE));
			rooms = (ArrayList<Room>) ois1.readObject();
			ois1.close();

		} catch (Exception e) {
			// Ignore
		}

		try {
			ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream(RES_FILE));
			reservations = (ArrayList<Reservation>) ois2.readObject();
			ois2.close();

		} catch (Exception e) {
			// Ignore
		}
	}
}

