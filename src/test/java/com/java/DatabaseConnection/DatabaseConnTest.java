package com.java.DatabaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatabaseConnTest {

    String url = "jdbc:mysql://192.168.100.151:3306/world";
    String username = "sidh";
    String password = "sidh";
    Connection connection = null;
    Statement statement;
    ResultSet resultSet;
    PreparedStatement preparedStatement;

    @BeforeTest
    void setup() {
        try {
            connection = DriverManager.getConnection(url, username, password);
            if (connection != null) {
                System.out.println("MySql connection done successfully");
            }
        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    @AfterTest
    void cleanUp() throws SQLException{
    
        resultSet.close();
        statement.close();
        connection.close();
    }

    @Test
    void testDbConn() throws Exception {

        Statement statement = connection.createStatement();
        String query = "SELECT * FROM city";
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            System.out.println("id: " + resultSet.getInt("id"));
            System.out.println("name: " + resultSet.getString("name"));
            System.out.println("CountryCode: " + resultSet.getString("CountryCode"));
            System.out.println("District: " + resultSet.getString("District"));
            System.out.println("Population: " + resultSet.getString("Population"));
            // System.out.println();

        }

        String query2 = "SELECT count(*) FROM city";
        ResultSet resultSet1 = statement.executeQuery(query2);

        while (resultSet1.next()) {

            System.out.println(resultSet);

        }

    }

    
}
