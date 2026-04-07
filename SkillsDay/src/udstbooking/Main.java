package udstbooking;

//Main.java - Main class that handles: view sessions, book seats, cancel bookings, track capacity, view bookings
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
 private List<Session> sessions;
 private List<Booking> bookings;
 private Scanner scanner;
 
 public Main() {
     sessions = new ArrayList<>();
     bookings = new ArrayList<>();
     scanner = new Scanner(System.in);
     initializeSessions();
 }
 
 private void initializeSessions() {
     sessions.add(new Session(1, "Java Programming", "10:00 AM - 12:00 PM", "Room A-101", 3));
     sessions.add(new Session(2, "UI/UX Design", "11:00 AM - 1:00 PM", "Room B-202", 2));
     sessions.add(new Session(3, "Agile Project Management", "1:00 PM - 3:00 PM", "Room C-303", 4));
     sessions.add(new Session(4, "Database Design", "2:00 PM - 4:00 PM", "Room A-105", 3));
 }
 
 // US1
 private void viewSessions() {
     System.out.println("\n═══════════════════════════════════════════════════════════════");
     System.out.println("                        ALL SESSIONS");
     System.out.println("═══════════════════════════════════════════════════════════════");
     
     if (sessions.isEmpty()) {
         System.out.println("No sessions available.");
         return;
     }
     
     System.out.printf("\n%-4s %-25s %-20s %-15s %-15s\n", "ID", "TITLE", "TIME", "LOCATION", "AVAILABILITY");
     System.out.println("─────────────────────────────────────────────────────────────────────────────────");
     
     for (Session session : sessions) {
         System.out.printf("%-4d %-25s %-20s %-15s %d/%d seats\n",
                 session.getId(),
                 session.getTitle(),
                 session.getTime(),
                 session.getLocation(),
                 session.getAvailableSeats(),
                 session.getCapacity());
     }
     
     System.out.println("\n📍 LOCATION LEGEND:");
     System.out.println("   Room A-101: Building A, First Floor");
     System.out.println("   Room A-105: Building A, First Floor");
     System.out.println("   Room B-202: Building B, Second Floor");
     System.out.println("   Room C-303: Building C, Third Floor");
 }
 
 // US2: 
 private void bookSeat() {
     System.out.println("\n═══════════════════════════════════════");
     System.out.println("           BOOK A SEAT");
     System.out.println("═══════════════════════════════════════");
     
     System.out.println("\nSessions with available seats:");
     boolean hasAvailable = false;
     for (Session session : sessions) {
         if (!session.isFull()) {
             System.out.println("  " + session);
             hasAvailable = true;
         }
     }
     
     if (!hasAvailable) {
         System.out.println(" No seats available in any session!");
         return;
     }
     
     System.out.print("\nEnter session ID: ");
     int sessionId = getValidInt();
     Session session = findSession(sessionId);
     
     if (session == null) {
         System.out.println(" Session not found!");
         return;
     }
     
     System.out.println("\n SESSION DETAILS:");
     System.out.println("   Title: " + session.getTitle());
     System.out.println("   Location: " + session.getLocation());
     System.out.println("   Time: " + session.getTime());
     System.out.println("   Available seats: " + session.getAvailableSeats());
     
     if (session.isFull()) {
         System.out.println("❌ This session is FULL! Capacity: " + session.getCapacity());
         return;
     }
     
     System.out.print("\nEnter your name: ");
     String name = scanner.nextLine().trim();
     if (name.isEmpty()) {
         System.out.println(" Name cannot be empty!");
         return;
     }
     
     System.out.print("Enter your email: ");
     String email = scanner.nextLine().trim().toLowerCase();
     if (!email.contains("@") || !email.contains(".")) {
         System.out.println(" Invalid email format!");
         return;
     }
     
     if (session.isStudentBooked(email)) {
         System.out.println(" You have already booked this session!");
         return;
     }
     
     if (session.addBooking(email)) {
         Booking booking = new Booking(name, email, session);
         bookings.add(booking);
         
         System.out.println("\n BOOKING SUCCESSFUL!");
         System.out.println("   Booking Reference: " + booking.getBookingReference());
         System.out.println("   Session: " + session.getTitle());
         System.out.println("   Location: " + session.getLocation());
         System.out.println("   Remaining seats: " + session.getAvailableSeats());
     } else {
         System.out.println(" Booking failed!");
     }
 }
 
 // US3: 
 private void cancelBooking() {
     System.out.println("\n═══════════════════════════════════════");
     System.out.println("          CANCEL BOOKING");
     System.out.println("═══════════════════════════════════════");
     
     System.out.print("\nEnter your email: ");
     String email = scanner.nextLine().trim().toLowerCase();
     
     if (!email.contains("@") || !email.contains(".")) {
         System.out.println(" Invalid email format!");
         return;
     }
     
     List<Booking> userBookings = new ArrayList<>();
     for (Booking booking : bookings) {
         if (booking.getStudentEmail().equals(email)) {
             userBookings.add(booking);
         }
     }
     
     if (userBookings.isEmpty()) {
         System.out.println("No bookings found for: " + email);
         return;
     }
     
     System.out.println("\nYour bookings:");
     for (int i = 0; i < userBookings.size(); i++) {
         Booking b = userBookings.get(i);
         System.out.printf("%d. %s (Location: %s) | Ref: %s\n", 
                 i+1, 
                 b.getSession().getTitle(),
                 b.getSession().getLocation(),
                 b.getBookingReference());
     }
     
     System.out.print("\nSelect booking number to cancel (0 to cancel): ");
     int choice = getValidInt();
     
     if (choice > 0 && choice <= userBookings.size()) {
         Booking toCancel = userBookings.get(choice - 1);
         Session session = toCancel.getSession();
         String studentEmail = toCancel.getStudentEmail();
         
         if (session.removeBooking(studentEmail)) {
             bookings.remove(toCancel);
             System.out.println("\n Booking cancelled!");
             System.out.println("   Session: " + session.getTitle());
             System.out.println("   Location: " + session.getLocation());
             System.out.println("   Seats now available: " + session.getAvailableSeats());
         } else {
             System.out.println(" Failed to cancel!");
         }
     } else if (choice != 0) {
         System.out.println(" Invalid choice!");
     }
 }
 
 // US4: 
 private void trackCapacity() {
     System.out.println("\n═══════════════════════════════════════════════════════════");
     System.out.println("                    CAPACITY TRACKING");
     System.out.println("═══════════════════════════════════════════════════════════");
     
     System.out.printf("\n%-25s %-15s %-10s %-10s %-10s\n", "SESSION", "LOCATION", "CAPACITY", "BOOKED", "AVAILABLE");
     System.out.println("─────────────────────────────────────────────────────────────────");
     
     for (Session session : sessions) {
         System.out.printf("%-25s %-15s %-10d %-10d %-10d\n",
                 session.getTitle(),
                 session.getLocation(),
                 session.getCapacity(),
                 session.getBookedSeats(),
                 session.getAvailableSeats());
     }
     
     int totalCapacity = sessions.stream().mapToInt(Session::getCapacity).sum();
     int totalBooked = sessions.stream().mapToInt(Session::getBookedSeats).sum();
     int totalAvailable = totalCapacity - totalBooked;
     
     System.out.println("─────────────────────────────────────────────────────────────────");
     System.out.printf("%-25s %-15s %-10d %-10d %-10d\n", "TOTAL", "All Rooms", totalCapacity, totalBooked, totalAvailable);
 }
 

 private void searchBookings() {
     System.out.println("\n═══════════════════════════════════════════════════════════");
     System.out.println("                 SEARCH MY BOOKINGS");
     System.out.println("═══════════════════════════════════════════════════════════");
     
     System.out.println("\nSearch by:");
     System.out.println("  1. Email Address");
     System.out.println("  2. Booking Reference ID (e.g., UDST-1234)");
     System.out.println("  3. View All Bookings");
     System.out.print("\nChoose search option: ");
     
     int searchChoice = getValidInt();
     
     switch (searchChoice) {
         case 1:
             searchByEmail();
             break;
         case 2:
             searchByReference();
             break;
         case 3:
             viewMyBookings();
             break;
         default:
             System.out.println("❌ Invalid option!");
     }
 }
 

 private void searchByEmail() {
     System.out.print("\nEnter email address to search: ");
     String email = scanner.nextLine().trim().toLowerCase();
     
     if (!email.contains("@") || !email.contains(".")) {
         System.out.println("❌ Invalid email format!");
         return;
     }
     
     List<Booking> foundBookings = new ArrayList<>();
     for (Booking booking : bookings) {
         if (booking.getStudentEmail().equals(email)) {
             foundBookings.add(booking);
         }
     }
     
     if (foundBookings.isEmpty()) {
         System.out.println("\n❌ No bookings found for email: " + email);
         return;
     }
     
     System.out.println("\n✅ Found " + foundBookings.size() + " booking(s) for: " + email);
     System.out.println("\n═══════════════════════════════════════════════════════════");
     System.out.printf("%-15s %-20s %-25s %-15s %-15s\n", 
             "Booking Ref", "Student Name", "Session Title", "Location", "Status");
     System.out.println("─────────────────────────────────────────────────────────────────────────────");
     
     for (Booking b : foundBookings) {
         System.out.printf("%-15s %-20s %-25s %-15s %-15s\n",
                 b.getBookingReference(),
                 truncate(b.getStudentName(), 20),
                 truncate(b.getSession().getTitle(), 25),
                 b.getSession().getLocation(),
                 "ACTIVE ✓");
     }
 }
 
 private void searchByReference() {
     System.out.print("\nEnter Booking Reference ID (e.g., UDST-1234): ");
     String ref = scanner.nextLine().trim().toUpperCase();
     
     if (!ref.startsWith("UDST-")) {
         System.out.println("❌ Invalid booking reference format! Should start with UDST-");
         return;
     }
     
     Booking foundBooking = null;
     for (Booking booking : bookings) {
         if (booking.getBookingReference().equals(ref)) {
             foundBooking = booking;
             break;
         }
     }
     
     if (foundBooking == null) {
         System.out.println("\n❌ No booking found with reference: " + ref);
         return;
     }
     
     System.out.println("\n BOOKING FOUND!");
     System.out.println("\n═══════════════════════════════════════════════════════════");
     System.out.println("                    BOOKING DETAILS");
     System.out.println("═══════════════════════════════════════════════════════════");
     System.out.println("   Booking Reference: " + foundBooking.getBookingReference());
     System.out.println("   Student Name:      " + foundBooking.getStudentName());
     System.out.println("   Student Email:     " + foundBooking.getStudentEmail());
     System.out.println("   Session Title:     " + foundBooking.getSession().getTitle());
     System.out.println("   Session Time:      " + foundBooking.getSession().getTime());
     System.out.println("   Location:          " + foundBooking.getSession().getLocation());
     System.out.println("   Status:            ACTIVE ✓");
     System.out.println("   Seat Number:       " + (getSeatNumber(foundBooking)));
 }
 

 private int getSeatNumber(Booking booking) {
     Session session = booking.getSession();
     List<Booking> sessionBookings = new ArrayList<>();
     for (Booking b : bookings) {
         if (b.getSession().getId() == session.getId()) {
             sessionBookings.add(b);
         }
     }
     for (int i = 0; i < sessionBookings.size(); i++) {
         if (sessionBookings.get(i).getBookingReference().equals(booking.getBookingReference())) {
             return i + 1;
         }
     }
     return 0;
 }
 

 private void viewMyBookings() {
     System.out.println("\n═══════════════════════════════════════════════════════════");
     System.out.println("                 MY BOOKINGS (In Memory)");
     System.out.println("═══════════════════════════════════════════════════════════");
     
     if (bookings.isEmpty()) {
         System.out.println("\n📭 No bookings found in the system.");
         System.out.println("   The ArrayList is empty.");
         System.out.println("   Memory location: " + bookings.hashCode());
         return;
     }
     
     System.out.printf("\n%-15s %-20s %-25s %-15s %-15s %-20s\n", 
             "Booking Ref", "Student Name", "Session Title", "Location", "Status", "Email");
     System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────");
     
     for (int i = 0; i < bookings.size(); i++) {
         Booking b = bookings.get(i);
         System.out.printf("%-15s %-20s %-25s %-15s %-15s %-20s\n",
                 b.getBookingReference(),
                 truncate(b.getStudentName(), 20),
                 truncate(b.getSession().getTitle(), 25),
                 b.getSession().getLocation(),
                 "ACTIVE ✓",
                 b.getStudentEmail());
     }
     
     System.out.println("\n─────────────────────────────────────────────────────────────────────────────────────────────");
     System.out.println(" ARRAYLIST SUMMARY:");
     System.out.println("   Total bookings in memory: " + bookings.size());
     System.out.println("   Memory address (hashCode): " + bookings.hashCode());
     System.out.println("   ArrayList object: " + bookings.getClass().getSimpleName());
     System.out.println("   Is empty? " + bookings.isEmpty());
     
     System.out.println("\n BOOKING INDEX POSITIONS:");
     for (int i = 0; i < bookings.size(); i++) {
         Booking b = bookings.get(i);
         System.out.println("   Index [" + i + "] → " + b.getBookingReference() + " | " + b.getStudentName() + " | " + b.getSession().getLocation());
     }
 }
 
 private String truncate(String str, int maxLength) {
     if (str == null) return "";
     if (str.length() <= maxLength) {
         return str;
     }
     return str.substring(0, maxLength - 3) + "...";
 }
 
 private Session findSession(int id) {
     for (Session session : sessions) {
         if (session.getId() == id) {
             return session;
         }
     }
     return null;
 }
 
 private int getValidInt() {
     while (true) {
         try {
             return Integer.parseInt(scanner.nextLine());
         } catch (NumberFormatException e) {
             System.out.print("Enter a valid number: ");
         }
     }
 }
 
 private void displayMenu() {
     System.out.println("\n┌─────────────────────────────────┐");
     System.out.println("│     UDST SKILLS DAY 2026        │");
     System.out.println("├─────────────────────────────────┤");
     System.out.println("│ 1. View All Sessions            │");
     System.out.println("│ 2. Book a Seat                  │");
     System.out.println("│ 3. Cancel Booking               │");
     System.out.println("│ 4. Track Capacity               │");
     System.out.println("│ 5. Search My Bookings           │"); 
     System.out.println("│ 6. View All Bookings (Memory)   │");
     System.out.println("│ 7. Exit                         │");
     System.out.println("└─────────────────────────────────┘");
     System.out.print("Choose option: ");
 }
 
 public void run() {
     System.out.println("\n WELCOME TO UDST SKILLS DAY BOOKING SYSTEM");
     System.out.println("All bookings are stored in ArrayList in memory\n");
     
     while (true) {
         displayMenu();
         int choice = getValidInt();
         
         switch (choice) {
             case 1:
                 viewSessions();
                 break;
             case 2:
                 bookSeat();
                 break;
             case 3:
                 cancelBooking();
                 break;
             case 4:
                 trackCapacity();
                 break;
             case 5:
                 searchBookings(); 
                 break;
             case 6:
                 viewMyBookings();
                 break;
             case 7:
                 System.out.println("\nThank you for using UDST Booking System!");
                 System.out.println("Have a great Skills Day!");
                 System.out.println("Final bookings in memory: " + bookings.size());
                 return;
             default:
                 System.out.println("Invalid option! Choose 1-7.");
         }
     }
 }
 
 public static void main(String[] args) {
     Main system = new Main();
     system.run();
 }
}