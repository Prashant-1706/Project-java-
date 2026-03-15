package com.travelflow.service;

import com.travelflow.model.Route;

public class SearchService {

    // LINEAR SEARCH
    public static int linearSearch(Route routes[], int count, String source, String destination){

        for(int i = 0; i < count; i++){

            if(routes[i].source.equalsIgnoreCase(source) &&
               routes[i].destination.equalsIgnoreCase(destination)){

                return i;
            }
        }

        return -1;
    }

    // BUBBLE SORT
    public static void sortRoutes(Route routes[], int count){

        for(int i = 0; i < count-1; i++){

            for(int j = 0; j < count-i-1; j++){

                if(routes[j].destination.compareToIgnoreCase(routes[j+1].destination) > 0){

                    Route temp = routes[j];
                    routes[j] = routes[j+1];
                    routes[j+1] = temp;
                }
            }
        }
    }

    // BINARY SEARCH
    public static int binarySearch(Route routes[], int count, String destination){

        int low = 0;
        int high = count - 1;

        while(low <= high){

            int mid = (low + high) / 2;

            int cmp = routes[mid].destination.compareToIgnoreCase(destination);

            if(cmp == 0)
                return mid;

            else if(cmp < 0)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return -1;
    }
}