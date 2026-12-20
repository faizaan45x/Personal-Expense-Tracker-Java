package com.expensetracker.service;

import java.util.*;

public class CollectionsLab {

    public static void demonstrate() {

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Food");
        arrayList.add("Transport");

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Shopping");
        linkedList.add("Medical");

        Set<String> categories = new HashSet<>(arrayList);
        categories.addAll(linkedList);

        Map<String, Integer> categoryCounts = new HashMap<>();

        for (String category : categories) {
            categoryCounts.put(category, category.length());
        }

        PriorityQueue<Integer> priorities = new PriorityQueue<>();
        priorities.add(30);
        priorities.add(10);
        priorities.add(20);

        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);
        System.out.println("Set: " + categories);
        System.out.println("Map: " + categoryCounts);
        System.out.println("PriorityQueue: " + priorities);
    }

    public static void main(String[] args) {

        System.out.println("===== COLLECTIONS LAB =====");

        demonstrate();

        System.out.println("===== COLLECTIONS LAB COMPLETED =====");
    }
}