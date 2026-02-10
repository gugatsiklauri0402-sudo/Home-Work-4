package org.example;

public class GeorgianChars {


    public String removeGeorgianChar(String input) {
        return input.replaceAll("[^ა-ჰ]", "");
    }


}