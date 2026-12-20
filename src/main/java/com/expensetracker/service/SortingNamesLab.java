package com.expensetracker.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingNamesLab {

    public static List<String> sortNames(String... names) {
        List<String> result = new ArrayList<>(List.of(names));
        Collections.sort(result, String.CASE_INSENSITIVE_ORDER);
        return result;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Sorted names: "
                + sortNames(args));
        } else {
            System.out.println(
                "Sorted names: "
                + sortNames("Rahim", "Karim", "Faiz", "Nadia")
            );
        }
    }
}