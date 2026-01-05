package service;

import db.DBConnectionProvider;
import model.Customer;
import model.Dish;
import model.DishCategory;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DishService {
    private Connection connection = DBConnectionProvider.getInstance().getConnection();



    public void addDish(Dish dish) {
        String sql = "INSERT INTO dish(name,price, category,available)VALUES(? ?,? ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, dish.getName());
            preparedStatement.setDouble(2, dish.getPrice());
            preparedStatement.setString(3, dish.getCategory().name());
            preparedStatement.setBoolean(4, dish.isAvailable());
            preparedStatement.executeUpdate();
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                dish.setId(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();


        }

    }

    public List<Dish> getByCategory(DishCategory category) {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM dish WHERE  category=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, category.name());
            ResultSet resultSet = preparedStatement.executeQuery(sql);

            while (resultSet.next()) {
                Dish dish = new Dish();
                dish.setId(resultSet.getInt("id"));
                dish.setName(resultSet.getNString("name"));
                dish.setPrice(resultSet.getDouble("price"));
                dish.setCategory(DishCategory.valueOf((resultSet.getNString("category"))));
                dish.setAvailable((resultSet.getBoolean("available")));
                dishes.add(dish);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dishes;
    }

    public void changeDish(Dish dish) {
        String sql = "UPDATE dish SET price = ?,name = ?, WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, String.valueOf(dish.getPrice()));
            preparedStatement.setString(2, dish.getName());
            preparedStatement.setString(3, String.valueOf(dish.getId()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void deleteDish(int id) {
        String sql = "DELETE FROM dish WHERE  Id=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    public List<Dish> getAllDishes() {
        String sql = "SELECT * FROM dish";
        List<Dish> dishs = new ArrayList<>();

        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                Dish dish = new Dish();
                resultSet.getInt("id");
                resultSet.getNString("name");
                resultSet.getDouble("price");
                DishCategory.valueOf((resultSet.getNString("category")));
                resultSet.getBoolean("available");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dishs();
    }

    private List<Dish> dishs() {
        String sql = "SELECT * FROM dish";
        List<Dish> dishes = new ArrayList<>();

        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                dishes.add(( Dish) resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dishes;
    }

}
