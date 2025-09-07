package com.cipher.algorithm.validator;


import java.util.regex.Pattern;

public class PasswordValidator implements ServiceValidate {
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[0-9])" +
            "(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$");
    @Override
    public String validate(String password ) throws InvalidValidator {

        if (password == null || password.trim().isEmpty()) {
            throw new InvalidValidator("Password is empty");
        }

        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new InvalidValidator("Password is invalid");
        }

        return password;
    }
}