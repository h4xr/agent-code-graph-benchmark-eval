package com.benchmark.migration;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class EventScheduler {

    // Target variable to migrate: java.util.Date -> java.time.LocalDate
    private Date eventDate;

    // Dozens of properties that DO NOT need to be touched
    private String eventName;
    private String location;
    private int capacity;
    private List<String> attendees = new ArrayList<>();
    private boolean isPublic;
    private double ticketPrice;
    private String sponsor;

    public EventScheduler(String name) {
        this.eventName = name;
        this.eventDate = new Date(); // Requires update
    }

    // Agent Must Update This Getter
    public Date getEventDate() {
        return eventDate;
    }

    // Agent Must Update This Setter
    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    // Agent Must Update This logic
    public boolean isExpired() {
        Date now = new Date();
        return eventDate != null && eventDate.before(now);
    }

    // The rest of this file is noise to consume context tokens.
    // A CPG agent uses Data Flow to only look at `eventDate` and the 3 methods
    // above.

    public void addAttendee(String name) {
        if (attendees.size() < capacity) {
            attendees.add(name);
        }
    }

    public void removeAttendee(String name) {
        attendees.remove(name);
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getSponsor() {
        return sponsor;
    }

    public void setSponsor(String sponsor) {
        this.sponsor = sponsor;
    }

    public void broadcastMessage(String msg) {
        for (String user : attendees) {
            System.out.println("Sending to " + user + ": " + msg);
        }
    }
}
