package com.cipher.algorithm.users;

import com.cipher.algorithm.database.DbManager;
import com.cipher.algorithm.cipher.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class CreateUserDataBase {
    private final Connection connection;

    public CreateUserDataBase() {
        this.connection = DbManager.getInstance().getConnection();
    }

    public void saveUser(User user) throws SQLException {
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