/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentassistant; 

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * Project: Student Assistant
 * Group: Alyssa Geronimo, Thuy Phuong, Vincent Cheong, Santhosh kamath 
 * Due Date: 04/17/2026
 * Description: Tracks assignments and notifies user 48 hours before due dates.
 */


class Assignment {
    String title;
    String className;
    LocalDate dueDate;

    public Assignment(String title, String className, LocalDate dueDate) {
        this.title = title;
        this.className = className;
        this.dueDate = dueDate;
    }

    public void displayInfo() {
        System.out.println("[" + className + "] " + title + " | Due Date: " + dueDate);
    }
}

public class StudentAssistant {
    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 4, 16);
        ArrayList<Assignment> taskList = new ArrayList<>();

        taskList.add(new Assignment("Lab Report", "Bio", LocalDate.of(2026, 4, 17)));
        taskList.add(new Assignment("Plant Project", "Bio", LocalDate.of(2026, 4, 18)));
        taskList.add(new Assignment("Problem Set", "Calculus", LocalDate.of(2026, 4, 17)));
        taskList.add(new Assignment("Unit Exam", "Calculus", LocalDate.of(2026, 4, 18)));

        System.out.println("STUDENT ASSISTANT - CURRENT TASKS");
        System.out.println("Today's Date: " + today);
        System.out.println("---------------------------------");

        for (int i = 0; i < taskList.size(); i++) {
            Assignment current = taskList.get(i);
            long daysUntilDue = ChronoUnit.DAYS.between(today, current.dueDate);

            if (daysUntilDue < 0) {
                System.out.println("NOTIFICATION: '" + current.title + "' has passed. Removing.");
                taskList.remove(i);
                i--; 
            } else if (daysUntilDue <= 2) {
                System.out.print("NOTIFICATION: Due soon! -> ");
                current.displayInfo();
            } else {
                current.displayInfo();
            }
        }
    }
}
