package com.cipher.algorithm.validator;

import com.cipher.algorithm.users.User;
import java.util.regex.Pattern;

public class EmailValidator implements ServiceValidate {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]" +
            "+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
    @Override
    public String validate(String email) throws InvalidValidator {

        if (email == null || email.trim().isEmpty()) {
            throw new InvalidValidator("Email is required");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidValidator("Email is not valid");
        }

        return email;
    }
}