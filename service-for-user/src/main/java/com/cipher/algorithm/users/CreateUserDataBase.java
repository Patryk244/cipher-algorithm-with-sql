package com.cipher.algorithm.users;

import com.cipher.algorithm.database.DbManager;
import com.cipher.algorithm.cipher.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;


public class CreateUserDataBase {
    private final Connection connection;
    private boolean userTableIsCreated = false;

    public CreateUserDataBase() {
        this.connection = DbManager.getInstance().getConnection();
    }

    public void initializeDatabase() throws SQLException {
        if (!userTableIsCreated) {
            createUsersTable();
            userTableIsCreated = true;
        }
    }

    private void createUsersTable() throws SQLException {
        String sql = """
                CREATE TABLE USERS (
                    ID SERIAL PRIMARY KEY,
                    FIRSTNAME VARCHAR(200) NOT NULL,
                    LASTNAME VARCHAR(200) NOT NULL,
                    EMAIL VARCHAR(200) NOT NULL,
                    PASSWORD VARCHAR(200) NOT NULL
                ) """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    public void saveUser(User user) throws SQLException {
        initializeDatabase();
        String sql = "INSERT INTO USERS (FIRSTNAME, LASTNAME, EMAIL, PASSWORD) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getFirstName());
            stmt.setString(2, user.getLastName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, CaesarCipher.encryptedPassword(user.getPassword(), 4));
            stmt.executeUpdate();
        }
    }
}