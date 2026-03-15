package com.travelflow.ds;

public class Stack {

    int arr[] = new int[20];
    int top = -1;

    public void push(int x){
        arr[++top] = x;
    }

    public int pop(){
        return arr[top--];
    }
}