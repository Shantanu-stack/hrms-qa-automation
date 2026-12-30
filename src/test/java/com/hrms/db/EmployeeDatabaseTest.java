package com.hrms.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class EmployeeDatabaseTest {

    private Connection connection;

    @BeforeClass
    public void setUpDatabase() throws SQLException {
        connection = DriverManager.getConnection(
                "jdbc:h2:mem:hrms;DB_CLOSE_DELAY=-1",
                "sa",
                ""
        );

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                    CREATE TABLE employees (
                        employee_id INT PRIMARY KEY,
                        first_name VARCHAR(50),
                        last_name VARCHAR(50),
                        department VARCHAR(50)
                    )
                    """);

            statement.executeUpdate("""
                    INSERT INTO employees
                    (employee_id, first_name, last_name, department)
                    VALUES
                    (1001, 'Aarav', 'Sharma', 'Quality Assurance')
                    """);
        }
    }

    @Test(description = "Validate employee record using SQL query")
    public void shouldValidateEmployeeRecord() throws SQLException {
        String sql = """
                SELECT first_name, last_name, department
                FROM employees
                WHERE employee_id = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, 1001);

            try (ResultSet resultSet = statement.executeQuery()) {
                Assert.assertTrue(
                        resultSet.next(),
                        "Employee record was not found"
                );

                Assert.assertEquals(
                        resultSet.getString("first_name"),
                        "Aarav"
                );

                Assert.assertEquals(
                        resultSet.getString("last_name"),
                        "Sharma"
                );

                Assert.assertEquals(
                        resultSet.getString("department"),
                        "Quality Assurance"
                );
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeDatabaseConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}