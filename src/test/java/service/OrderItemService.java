package service;

import db.DBConnectionProvider;
import model.Dish;
import model.Order;
import model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

public class OrderItemService {

    private Connection connection = DBConnectionProvider.getInstance().getConnection();

    public void addOrderItem(OrderItem orderItem) {
        String sql = "INSERT INTO orderItem(order-id,product_name,price,quantity)VALUES(? ?,? ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, orderItem.getOrderId());
            preparedStatement.setString(2, orderItem.getProductName());
            preparedStatement.setDouble(3, orderItem.getPrice());
            preparedStatement.setInt(4, orderItem.getQuantity());
            preparedStatement.executeUpdate();
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                orderItem.setOrderId(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void addItemToOrder(int orderId, Dish dish, int quantity) {
        String sql = "INSERT INTO order_item(order_id, dish_id,price,quantity)VALUES(? ,? ,?,? )";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, orderId);
            preparedStatement.setInt(2, dish.getId());
            preparedStatement.setDouble(3, dish.getPrice());
            preparedStatement.setInt(4, quantity);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
