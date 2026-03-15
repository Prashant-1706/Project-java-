package com.travelflow.manager;

import com.travelflow.model.Route;

public class RouteManager {

    public Route routes[] = new Route[20];
    public int count = 0;

    public void addRoute(Route r){
        routes[count++] = r;
    }
}