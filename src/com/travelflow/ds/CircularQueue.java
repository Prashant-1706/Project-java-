package com.travelflow.ds;

import com.travelflow.model.Booking;

public class CircularQueue {

    Booking arr[] = new Booking[10];
    int front = -1;
    int rear = -1;

    public void enqueue(Booking b){

        if((rear + 1) % 10 == front){
            System.out.println("Refund Queue Full");
            return;
        }

        if(front == -1){
            front = 0;
            rear = 0;
        }
        else{
            rear = (rear + 1) % 10;
        }

        arr[rear] = b;
    }

    public Booking dequeue(){

        if(front == -1){
            return null;
        }

        Booking b = arr[front];

        if(front == rear){
            front = -1;
            rear = -1;
        }
        else{
            front = (front + 1) % 10;
        }

        return b;
    }
}