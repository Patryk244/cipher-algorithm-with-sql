package com.cipher.algorithm.users;
import com.cipher.algorithm.validator.*;

public class User {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    public User(int id, String firstName, String lastName, String email, String password) {
        this.firstName = new NamesValidator().validate(firstName);
        this.lastName = new NamesValidator().validate(lastName);
        this.email = new EmailValidator().validate(email);
        this.password = new  PasswordValidator().validate(password);
    }


    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "{ firstname: " + firstName + ", lastname: " + lastName + ", email: " + email + ", password: " + password + "}";
    }
}
