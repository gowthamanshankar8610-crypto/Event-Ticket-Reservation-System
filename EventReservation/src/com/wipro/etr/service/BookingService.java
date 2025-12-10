package com.wipro.etr.service;
import java.util.ArrayList;

import com.wipro.etr.entity.Booking;
import com.wipro.etr.entity.Event;
import com.wipro.etr.entity.User;
import com.wipro.etr.util.BookingNotFoundException;
import com.wipro.etr.util.EventFullException;
import com.wipro.etr.util.EventNotFoundException;
import com.wipro.etr.util.InvalidUserException;

public class BookingService {

    private ArrayList<User> users;
    private ArrayList<Event> events;
    private ArrayList<Booking> bookings;

    public BookingService(ArrayList<User> users, ArrayList<Event> events, ArrayList<Booking> bookings) {
        this.users = users;
        this.events = events;
        this.bookings = bookings;
    }

    public boolean validateUser(String userId) throws InvalidUserException {
        for (User u : users) {
            if (u.getUserId().equals(userId)) {
                return true;
            }
        }
        throw new InvalidUserException("User not found: " + userId);
    }

    public Event findEvent(String eventId) throws EventNotFoundException {
        for (Event e : events) {
            if (e.getEventId().equals(eventId)) {
                return e;
            }
        }
        throw new EventNotFoundException("Event not found: " + eventId);
    }
    public double calculateFare(Event event, int seats) {
        return event.getTicketPrice() * seats;
    }

    public Booking bookTicket(String userId, String eventId, int seats) throws Exception {

        validateUser(userId);

        Event event = findEvent(eventId);
        if (event.getAvailableSeats() < seats) {
            throw new EventFullException("Not enough seats available.");
        }

        double totalFare = calculateFare(event, seats);

        String bookingId = "BKG" + (bookings.size() + 1);

        event.setAvailableSeats(event.getAvailableSeats() - seats);

        Booking booking = new Booking(bookingId, userId, eventId, seats, totalFare);

        bookings.add(booking);

        return booking;
    }
    
    public void cancelBooking(String bookingId) throws BookingNotFoundException {
        Booking target = null;

        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }

        if (target == null) {
            throw new BookingNotFoundException("Booking not found: " + bookingId);
        }

        try {
            Event ev = findEvent(target.getEventId());
            ev.setAvailableSeats(ev.getAvailableSeats() + target.getSeatsBooked());
        } catch (EventNotFoundException ignored) {}

        bookings.remove(target);
    }

    public void printUserBookings(String userId) {
        System.out.println("\nBookings for User: " + userId);

        for (Booking b : bookings) {
            if (b.getUserId().equals(userId)) {
                try {
                    Event e = findEvent(b.getEventId());
                    System.out.println("Booking ID: " + b.getBookingId());
                    System.out.println("Event: " + e.getEventName());
                    System.out.println("Date: " + e.date);
                    System.out.println("Seats: " + b.getSeatsBooked());
                    System.out.println("Total Fare: " + b.getTotalFare());
                } catch (Exception ignored) {}
            }
        }
    }
}
