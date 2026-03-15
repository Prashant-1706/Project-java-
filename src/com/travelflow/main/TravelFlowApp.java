package com.travelflow.main;

import java.util.Scanner;

import com.travelflow.model.User;
import com.travelflow.model.Booking;
import com.travelflow.model.Route;

import com.travelflow.manager.UserManager;
import com.travelflow.manager.BookingManager;
import com.travelflow.manager.RouteManager;

public class TravelFlowApp {

    static Scanner s = new Scanner(System.in);

    static RouteManager routeManager = new RouteManager();
    static UserManager userManager = new UserManager();
    static BookingManager bookingManager = new BookingManager();

    static Booking refundList[] = new Booking[20];
    static int refundCount = 0;

    // ADD ROUTE
    static void addRoute(){

        Route r = new Route();

        System.out.println("Enter Source");
        r.source = s.nextLine();

        System.out.println("Enter Destination");
        r.destination = s.nextLine();

        System.out.println("Enter Price");
        r.price = s.nextDouble();
        s.nextLine();

        routeManager.addRoute(r);

        System.out.println("Route Added Successfully");
    }

    // LINEAR SEARCH
    static void searchRouteLinear(){

        System.out.println("Enter Source");
        String source = s.nextLine();

        System.out.println("Enter Destination");
        String destination = s.nextLine();

        for(int i = 0; i < routeManager.count; i++){

            if(routeManager.routes[i].source.equalsIgnoreCase(source) &&
               routeManager.routes[i].destination.equalsIgnoreCase(destination)){

                Route r = routeManager.routes[i];

                System.out.println("Route Found");
                System.out.println(r.source + " -> " + r.destination + " Price: " + r.price);
                return;
            }
        }

        System.out.println("Route Not Found");
    }

    // SORT ROUTES (Bubble Sort)
    static void sortRoutes(){

        for(int i = 0; i < routeManager.count - 1; i++){

            for(int j = 0; j < routeManager.count - i - 1; j++){

                if(routeManager.routes[j].destination.compareToIgnoreCase(
                        routeManager.routes[j+1].destination) > 0){

                    Route temp = routeManager.routes[j];
                    routeManager.routes[j] = routeManager.routes[j+1];
                    routeManager.routes[j+1] = temp;
                }
            }
        }
    }

    // BINARY SEARCH
    static void searchRouteBinary(){

        sortRoutes();

        System.out.println("Enter Destination");
        String destination = s.nextLine();

        int low = 0;
        int high = routeManager.count - 1;

        while(low <= high){

            int mid = (low + high) / 2;

            int cmp = routeManager.routes[mid].destination
                    .compareToIgnoreCase(destination);

            if(cmp == 0){

                Route r = routeManager.routes[mid];

                System.out.println("Route Found");
                System.out.println(r.source + " -> " + r.destination + " Price: " + r.price);
                return;
            }

            else if(cmp < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        System.out.println("Route Not Found");
    }

    // REGISTER USER
    static void registerUser(){

        User u = new User();

        System.out.println("Enter User ID");
        u.id = s.nextInt();
        s.nextLine();

        System.out.println("Enter Name");
        u.name = s.nextLine();

        System.out.println("Enter Phone");
        u.phone = s.nextLine();

        System.out.println("Enter From City");
        u.source = s.nextLine();

        System.out.println("Enter Destination");
        u.destination = s.nextLine();

        userManager.addUser(u);

        System.out.println("User Registered Successfully");
    }

    // SHOW USERS
    static void showUsers(){

        System.out.println("\nTotal Users Registered: " + userManager.count);

        for(int i = 0; i < userManager.count; i++){

            User u = userManager.users[i];

            System.out.println("\nName: " + u.name);
            System.out.println("From: " + u.source);
            System.out.println("To: " + u.destination);
        }
    }

    // CREATE BOOKING
    static Booking createBooking(){

        Booking b = new Booking();

        System.out.println("Enter Booking ID");
        b.id = s.nextInt();
        s.nextLine();

        System.out.println("Enter Passenger Name");
        b.name = s.nextLine();

        System.out.println("Enter Phone");
        b.phone = s.nextLine();

        System.out.println("Enter Amount");
        b.amount = s.nextDouble();
        s.nextLine();

        return b;
    }

    // PROCESS BOOKING
    static void processBooking(){

        Booking b = bookingManager.processBooking();

        if(b == null){
            System.out.println("No Booking Requests");
            return;
        }

        System.out.println("\nBooking Confirmed");

        System.out.println("ID: " + b.id);
        System.out.println("Name: " + b.name);
        System.out.println("Phone: " + b.phone);
        System.out.println("Amount: " + b.amount);
    }

    // ADD REFUND
    static void addRefund(){

        Booking rb = new Booking();

        System.out.println("Enter Booking ID");
        rb.id = s.nextInt();
        s.nextLine();

        System.out.println("Enter Name");
        rb.name = s.nextLine();

        bookingManager.addRefund(rb);

        refundList[refundCount++] = rb;

        System.out.println("Refund Request Added");
    }

    // PROCESS REFUND
    static void processRefund(){

        Booking b = bookingManager.processRefund();

        if(b == null){
            System.out.println("No Refund Requests");
            return;
        }

        System.out.println("Refund Processed for " + b.name);
    }

    // FINAL REPORT
    static void finalReport(){

        System.out.println("\n===== FINAL TRAVELFLOW REPORT =====");

        System.out.println("Total Users Registered: " + userManager.count);

        System.out.println("\nRefund Requests:");

        if(refundCount == 0){
            System.out.println("No Refund Requests");
        }
        else{

            for(int i = 0; i < refundCount; i++){

                Booking b = refundList[i];

                System.out.println("User: " + b.name);
            }
        }
    }

    public static void main(String[] args){

        int ch;

        while(true){

            System.out.println("\n===== TravelFlow System =====");

            System.out.println("1 Register User");
            System.out.println("2 Show Users");
            System.out.println("3 Add Booking Request");
            System.out.println("4 Process Booking");
            System.out.println("5 Add Refund Request");
            System.out.println("6 Process Refund");
            System.out.println("7 Final Report");
            System.out.println("8 Add Route");
            System.out.println("9 Search Route Linear");
            System.out.println("10 Search Route Binary");
            System.out.println("11 exit");

            ch = s.nextInt();
            s.nextLine();

            switch(ch){

                case 1: registerUser(); break;
                case 2: showUsers(); break;

                case 3:
                    Booking b = createBooking();
                    bookingManager.addBooking(b);
                    System.out.println("Booking Request Added");
                    break;

                case 4: processBooking(); break;
                case 5: addRefund(); break;
                case 6: processRefund(); break;
                case 7: finalReport(); break;
                case 8: addRoute(); break;
                case 9: searchRouteLinear(); break;
                case 10: searchRouteBinary(); break;
                case 11: System.exit(0);
          
            }
        }
    }
}