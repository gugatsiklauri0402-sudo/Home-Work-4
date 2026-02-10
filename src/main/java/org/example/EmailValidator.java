package org.example;

public class EmailValidator {


    public void isValid(String email) {
        if (email.contains("@") && email.contains(".")) {
            System.out.println(true);
        } else {
            System.out.println(false);

        }

    }


}
