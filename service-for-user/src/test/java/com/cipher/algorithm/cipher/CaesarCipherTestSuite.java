package com.cipher.algorithm.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class CaesarCipherTestSuite {

    private String password;
    private int key;
    private String encryptedPassword;
    private String decryptedPassword;

    @BeforeEach
    void setUp() {
        password = "password";
        key = 4;
    }

    @Test
    void passwordIsEncrypted() {
        encryptedPassword = CaesarCipher.encryptedPassword(password, key);
        System.out.println(encryptedPassword);
        assertNotEquals(encryptedPassword, password);
    }

    @Test
    void passwordIsDecrypted() {
        encryptedPassword = CaesarCipher.encryptedPassword(password, key);
        decryptedPassword = CaesarCipher.decryptedPassword(encryptedPassword, key);
        assertEquals(decryptedPassword, encryptedPassword);
    }
}