package com.cipher.algorithm.database;

import com.cipher.algorithm.users.CreateUserDataBase;
import com.cipher.algorithm.users.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.sql.*;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DbManagerTestSuite {

    private DbManager dbManager;


    @BeforeEach
    void setUp() throws SQLException {
        dbManager = DbManager.getInstance();
    }

    @Test
    void testConnect() throws SQLException {
        assertNotNull(dbManager.getConnection());
    }

    @Test
    void createUsers() throws SQLException {
        User user = new User(0, "Patryk", "Rejent",
                "patryk@example.com", "Haslo@2025");
        User user2 = new User(1, "Anna", "Kowalska",
                "anna.kowalska@example.com", "Anna@2025");
        User user3 = new User(2, "Janek", "Nowak",
                "jan.nowak@example.com", "Janek@2025");
        User user4 = new User(3, "Karolina", "Wisniewska",
                "karolina.w@example.com", "Karolina@2025");
        User user5 = new User(4, "Marek", "Lewandowski",
                "marek.lew@example.com", "Marek@2025");
        CreateUserDataBase  createUserDataBase = new CreateUserDataBase();
        createUserDataBase.saveUser(user);
        createUserDataBase.saveUser(user2);
        createUserDataBase.saveUser(user3);
        createUserDataBase.saveUser(user4);
        createUserDataBase.saveUser(user5);
        Statement stmt = dbManager.getConnection().createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM USERS");
        assertTrue(rs.next());
    }
}