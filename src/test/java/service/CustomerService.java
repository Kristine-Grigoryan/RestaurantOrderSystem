package service;

import db.DBConnectionProvider;
import model.Customer;
import model.Dish;
import model.DishCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private Connection connection = DBConnectionProvider.getInstance().getConnection();


    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (name, phone,email )VALUES(?,?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, customer.getName());
            preparedStatement.setString(2, customer.getEmail());
            preparedStatement.setString(3, customer.getPhone());
            preparedStatement.executeUpdate();
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                customer.setId(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Customer findCustomerById(int id) {
        String sql = "SELECT * FROM customer WHERE id = ? ";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Customer customer = new Customer();
                resultSet.getInt("id");
                resultSet.getNString("name");
                resultSet.getString("phone");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;

    }

    public List<Customer> getAllCustomers() {
        String sql = "SELECT * FROM customer";
        List<Customer> customers = new ArrayList<>();

        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                Customer customer = new Customer();
                resultSet.getInt("id");
                resultSet.getNString("name");
                resultSet.getString("phone");

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }

}



