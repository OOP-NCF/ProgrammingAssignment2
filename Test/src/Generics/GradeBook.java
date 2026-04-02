package Generics;

import java.util.ArrayList;
import java.util.Collections;

public class GradeBook<T extends Comparable<T>> {

    private String courseName;
    private ArrayList<T> grades;

    public GradeBook(String courseName) {
        this.courseName = courseName;
        this.grades = new ArrayList<>();
    }

    public void addGrade(T grade) {
        grades.add(grade);
    }

    public T getHighest() {
        return Collections.max(grades);
    }

    public T getLowest() {
        return Collections.min(grades);
    }

    public int count() {
        return grades.size();
    }

    public void printAll() {
        System.out.println(courseName);
        for (T grade : grades) {
            System.out.println(grade);
        }
    }
}