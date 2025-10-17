package com.java.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatabaseInsertOperations {

    String url = "jdbc:mysql://192.168.100.151:3306/sakila";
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

        System.out.println("Inside cleanUp Method");
    
        resultSet.close();
        statement.close();
        preparedStatement.close();
        if (connection != null) {
            connection.close();
            System.out.println("MySql connection Closed successfully");
        }
        
    }

    @Test
    void testInsert() throws SQLException{

        LocalDate localDate = LocalDate.now(); // Get the current date
        Date sqlDate = Date.valueOf(localDate);

        String queryString = "insert into city values(?,?,?,?) ";

        preparedStatement = connection.prepareStatement(queryString);
        preparedStatement.setInt(1, 604);
        preparedStatement.setString(2, "Sawantwadi");
        preparedStatement.setString(3, "25");
        preparedStatement.setDate(4, sqlDate);
        System.out.println(preparedStatement.toString());

        preparedStatement.executeUpdate();
    }


}
