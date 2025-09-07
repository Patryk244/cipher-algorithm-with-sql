package com.cipher.algorithm.validator;

import java.util.regex.Pattern;

public class NamesValidator implements ServiceValidate {
    private static final Pattern NAME_PATTERN =  Pattern.compile("^[a-zA-Z]{3,}$");
    @Override
    public String validate(String name) throws InvalidValidator {
        if (name == null || name.isEmpty()) {
            throw new InvalidValidator("firstname or lastname is null or empty");
        }

        if (!NAME_PATTERN.matcher(name).matches()) {
            throw new InvalidValidator("firstname or lastname is invalid");
        }

        return name;
    }
}