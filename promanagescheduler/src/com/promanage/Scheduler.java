package com.promanage;

import java.util.*;

public class Scheduler { public static void schedule(List<Project> list) {

    list.sort((a, b) -> b.revenue - a.revenue);

    String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
    Project[] plan = new Project[5];

    for (Project p : list) {
        for (int d = Math.min(4, p.deadline - 1); d >= 0; d--) {
            if (plan[d] == null) {
                plan[d] = p;
                break;
            }
        }
    }

    int total = 0;

    System.out.println("\nWeekly Schedule:");
    for (int i = 0; i < 5; i++) {
        if (plan[i] != null) {
            System.out.println(days[i] + " → " + plan[i].title);
            total += plan[i].revenue;
        }
    }

    System.out.println("Total Revenue = " + total);
}
}
