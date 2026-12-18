package com.pathfinder;

public class Arrays {

    public static void main(String[] args) {

        String[] places = {
            "Library",
            "Canteen",
            "Computer Lab",
            "Auditorium",
            "Admin Block"
        };

        System.out.println("===== CAMPUS PLACES =====");

        for (int i = 0; i < places.length; i++) {
            System.out.println(places[i]);
        }
    }
}