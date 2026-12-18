package com.pathfinder;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<String> places = new ArrayList<>();

        places.add("Library");
        places.add("Canteen");
        places.add("Computer Lab");
        places.add("Auditorium");
        places.add("Admin Block");

        System.out.println("===== CAMPUS PLACES =====");

        for (int i = 0; i < places.size(); i++) {
            System.out.println(places.get(i));
        }
    }
}