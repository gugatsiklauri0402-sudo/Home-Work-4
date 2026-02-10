package org.example;


public class Main {
    public static void main(String[] args) {
        //დავალება 1
        SchoolSchedule schedule = new SchoolSchedule();
        schedule.printScheduleForDay("ხუთშაბათი");


        //დავალება 2
        GeorgianNameGenerator generator = new GeorgianNameGenerator();
        generator.names();
        generator.getRandomName();


        //დავალება 3
        GradeStats gradeStats = new GradeStats();
        int[] grades = {100, 95, 90, 85, 80, 75, 70};
        gradeStats.printStats(grades);


        //დავალება 4
        EmailValidator emailValidator = new EmailValidator();
        emailValidator.isValid("automation@gmail.com");

        // დავალება 5
        GeorgianChars georgianChars = new GeorgianChars();
        System.out.println(georgianChars.removeGeorgianChar("automation ტესტინგ"));


        //დავალება 6

        TestDataFromFile testDataFromFile = new TestDataFromFile();
        testDataFromFile.printNames();


        // დავალება 7


        StudentSorter sorter = new StudentSorter();
        Student student = new Student("", 0);
        sorter.printStudents();


    }
}











