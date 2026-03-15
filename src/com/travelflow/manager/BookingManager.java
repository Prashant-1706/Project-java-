package com.travelflow.manager;

import com.travelflow.model.Booking;
import com.travelflow.ds.Queue;
import com.travelflow.ds.CircularQueue;

public class BookingManager {

    Queue bookingQueue = new Queue();
    CircularQueue refundQueue = new CircularQueue();

    public void addBooking(Booking b){
        bookingQueue.enqueue(b);
    }

    public Booking processBooking(){
        return bookingQueue.dequeue();
    }

    public void addRefund(Booking b){
        refundQueue.enqueue(b);
    }

    public Booking processRefund(){
        return refundQueue.dequeue();
    }
}