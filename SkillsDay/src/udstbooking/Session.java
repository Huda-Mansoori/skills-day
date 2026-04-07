package udstbooking;

import java.util.ArrayList;
import java.util.List;

public class Session {
 private int id;
 private String title;
 private String time;
 private String location;     
 private int capacity;
 private int bookedSeats;
 private List<String> studentEmails;  
 
 public Session(int id, String title, String time, String location, int capacity) {
     this.id = id;
     this.title = title;
     this.time = time;
     this.location = location;  
     this.capacity = capacity;
     this.bookedSeats = 0;
     this.studentEmails = new ArrayList<>();
 }
 
 // Getters
 public int getId() { return id; }
 public String getTitle() { return title; }
 public String getTime() { return time; }
 public String getLocation() { return location; }  
 public int getCapacity() { return capacity; }
 public int getBookedSeats() { return bookedSeats; }
 public int getAvailableSeats() { return capacity - bookedSeats; }
 public boolean isFull() { return bookedSeats >= capacity; }
 
 // Check if student already booked
 public boolean isStudentBooked(String email) {
     return studentEmails.contains(email.toLowerCase());
 }
 
 // Add booking - returns true if successful
 public boolean addBooking(String studentEmail) {
     if (isFull()) {
         return false;
     }
     if (isStudentBooked(studentEmail)) {
         return false;
     }
     studentEmails.add(studentEmail.toLowerCase());
     bookedSeats++;
     return true;
 }
 
 // Remove booking - returns true if successful
 public boolean removeBooking(String studentEmail) {
     if (studentEmails.remove(studentEmail.toLowerCase())) {
         bookedSeats--;
         return true;
     }
     return false;
 }
 
 @Override
 public String toString() {
     return String.format("[%d] %s | %s | %s | Seats: %d/%d", 
             id, title, time, location, bookedSeats, capacity);
 }
 
 public String getDetails() {
     return String.format("Title: %s\nTime: %s\nLocation: %s\nCapacity: %d\nBooked: %d\nAvailable: %d",
             title, time, location, capacity, bookedSeats, getAvailableSeats());
 }
}