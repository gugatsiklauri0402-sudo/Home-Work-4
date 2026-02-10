package org.example;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestDataFromFile {
    String file = "names.txt";

    public void printNames() {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && startWith(line)) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file" + e.getMessage());
        }
    }

    public boolean startWith(String name) {
        char ch = name.charAt(0);
        return ch == 'ა' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ';
    }
}
