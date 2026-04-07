package udstbooking;

import java.util.Random;

public class Booking {
 private String studentName;
 private String studentEmail;
 private Session session;
 private String bookingReference;
 
 public Booking(String studentName, String studentEmail, Session session) {
     this.studentName = studentName;
     this.studentEmail = studentEmail.toLowerCase();
     this.session = session;
     this.bookingReference = generateBookingRef();
 }
 
 private String generateBookingRef() {
     Random rand = new Random();
     int refNum = 1000 + rand.nextInt(9000);
     return "UDST-" + refNum;
 }
 
 public String getStudentName() { return studentName; }
 public String getStudentEmail() { return studentEmail; }
 public Session getSession() { return session; }
 public String getBookingReference() { return bookingReference; }
 
 @Override
 public String toString() {
     return String.format("Ref: %s | Student: %s | Session: %s", 
             bookingReference, studentName, session.getTitle());
 }
}