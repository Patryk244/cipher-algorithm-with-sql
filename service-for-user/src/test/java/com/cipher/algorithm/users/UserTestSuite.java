package com.cipher.algorithm.users;

import org.junit.jupiter.api.Test;

class UserTestSuite {

    @Test
    void createUser() {
        User user = new User(1,"Patryk", "Rejent",
                "patrykrejent@wp.pl", "Haslo@2025");
        System.out.println(user);
    }
}