package org.example;

import java.util.*;

public class SchoolSchedule {

    private Map<String, List<String>> schedule;

    public SchoolSchedule() {
        schedule = new HashMap<>();

        schedule.put("ორშაბათი", Arrays.asList("მათემატიკა", "ქართული", "ინგლისური"));
        schedule.put("სამშაბათი", Arrays.asList("ფიზიკა", "ქიმია", "ისტორია"));
        schedule.put("ოთხშაბათი", Arrays.asList("ბიოლოგია", "გეოგრაფია", "ქიმია"));
        schedule.put("ხუთშაბათი", Arrays.asList("მათემატიკა", "ფიზიკა", "სპორტი"));
        schedule.put("პარასკევი", Arrays.asList("ქართული", "ინგლისური", "ხელოვნება"));
    }

    public void printScheduleForDay(String day) {
        List<String> subjects = schedule.get(day);

        if (subjects != null) {
            System.out.println(day + " განრიგი:");
            for (String subject : subjects) {
                System.out.println(subject);
            }
        } else {
            System.out.println("დასვენებაა");
        }
    }


}



