package com.travelflow.ds;

class Node{
    int data;
    Node next;
}

public class LinkedList {

    Node head;

    public void insert(int x){

        Node n = new Node();
        n.data = x;

        if(head == null)
            head = n;
        else{

            Node temp = head;

            while(temp.next != null)
                temp = temp.next;

            temp.next = n;
        }
    }
}