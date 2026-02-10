package org.example;


public class GradeStats {

    public static void printStats(int[] grades) {
        int sum = 0;
        int min = grades[0];
        int max = grades[0];

        for (int i : grades) {
            sum += i;
            if (i < min) min = i;
            if (i > max) max = i;
        }

        double avg = (double) sum / grades.length;

        System.out.println("საშუალო ქულა: " + avg);
        System.out.println("მინიმალური ქულა: " + min);
        System.out.println("მაქსიმალური ქულა: " + max);
    }


}


