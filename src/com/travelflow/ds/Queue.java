package com.travelflow.ds;

import com.travelflow.model.Booking;

public class Queue {

    Booking arr[] = new Booking[20];
    int front = -1;
    int rear = -1;

    public void enqueue(Booking b){

        if(rear == 19)
            return;

        if(front == -1)
            front = 0;

        arr[++rear] = b;
    }

    public Booking dequeue(){

        if(front == -1 || front > rear)
            return null;

        return arr[front++];
    }
}