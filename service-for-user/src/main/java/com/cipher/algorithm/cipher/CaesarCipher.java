package com.cipher.algorithm.cipher;

public class CaesarCipher {
    public static String encryptedPassword(String password, int key) {
        StringBuilder encryptedPassword = new StringBuilder();
        for (int i = 0; i < password.length(); i++) {
            char sign = password.charAt(i);

            if (Character.isLetter(sign)) {
                char currentChar = Character.isUpperCase(sign) ? 'A' : 'a';
                encryptedPassword.append(((sign - currentChar + key) % 26) + currentChar);
            } else {
                encryptedPassword.append(sign);
            }
        }
        return encryptedPassword.toString();
    }

    public static String decryptedPassword(String password, int key) {
        return encryptedPassword(password, 26 - key);
    }
}