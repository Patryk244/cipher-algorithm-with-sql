package com.cipher.algorithm.validator;

import com.cipher.algorithm.users.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ValidatorTestSuite {
    User mockUser;

    @BeforeEach
    void setup() {
        mockUser = mock(User.class);
    }

    @Test
    void emailValidatorTest() {
        ServiceValidate emailValidator = new EmailValidator();
        when(mockUser.getEmail()).thenReturn("patrykrejent@wp.pl");
        String email = mockUser.getEmail();
        String result = emailValidator.validate(email);
        assertEquals("patrykrejent@wp.pl", result);
    }

    @Test
    void passwordValidatorTest() {
        ServiceValidate passwordValidator = new PasswordValidator();
        when(mockUser.getPassword()).thenReturn("Haslo@2025");
        String password = mockUser.getPassword();
        String result = passwordValidator.validate(password);
        assertEquals("Haslo@2025", result);
    }

    @Test
    void firstnameValidatorTest() {
        ServiceValidate namesValidator = new NamesValidator();
        when(mockUser.getFirstName()).thenReturn("Patryk");
        String firstname = mockUser.getFirstName();
        String result = namesValidator.validate(firstname);
        assertEquals("Patryk", result);
    }

    @Test
    void lastnameValidatorTest() {
        ServiceValidate namesValidator = new NamesValidator();
        when(mockUser.getLastName()).thenReturn("Rejent");
        String lastName = mockUser.getLastName();
        String result = namesValidator.validate(lastName);
        assertEquals("Rejent", result);
    }
}