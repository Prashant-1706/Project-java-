package com.travelflow.ds;

public class PriorityQueue {

    int arr[] = new int[20];
    int size = 0;

    public void insert(int x){

        int i = size-1;

        while(i>=0 && arr[i] > x){
            arr[i+1] = arr[i];
            i--;
        }

        arr[i+1] = x;
        size++;
    }
}