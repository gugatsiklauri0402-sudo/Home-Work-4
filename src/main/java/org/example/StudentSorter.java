package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class StudentSorter {

    public void printStudents() {
        List<Student> students = new ArrayList<Student>();
        students.add(new Student("მარი", 80));
        students.add(new Student("გუგა", 94));
        students.add(new Student("სალომე", 100));
        students.add(new Student("გიორგი", 76));


        sortStudents(students);
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void sortStudents(List<Student> students) {
        students.sort(Comparator.comparing(Student::getScore).reversed());
    }


}
