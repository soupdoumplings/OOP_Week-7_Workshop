package com.workshop.student;

import java.util.ArrayList;

/**
 * Calculates average grades.
 */
public class GradeCalculator {

    public static double calculateAverage(ArrayList<Student> students) {
        double sum = 0;

        for (Student s : students) {
            sum += s.getGrade();
        }

        return students.size() > 0 ? sum / students.size() : 0;
    }
}
