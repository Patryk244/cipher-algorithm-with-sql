package com.cipher.algorithm.validator;

import com.cipher.algorithm.users.User;

public interface ServiceValidate {
    String validate(String value) throws InvalidValidator;
}