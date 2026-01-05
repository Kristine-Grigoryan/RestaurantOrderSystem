package service;

import db.DBConnectionProvider;
import model.Customer;
import model.Dish;
import model.Order;
import model.OrderItem;
import model.OrderStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import static javax.swing.SwingWorker.StateValue.PENDING;
import static model.OrderStatus.PREPARING;
import static model.OrderStatus.READY;

public class OrderService {


    private Connection connection = DBConnectionProvider.getInstance().getConnection();

    public void addOrder(Order order) {
        String sql = "INSERT INTO order(customer_id,order_date,total_price,status)VALUES(? ?,? ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, Integer.parseInt(order.getCustomerId()));
            preparedStatement.setTimestamp(2, Timestamp.valueOf(order.getOrderDate()));
            preparedStatement.setDouble(3, order.getTotalPrice());
            preparedStatement.setString(4, order.getStatus());
            preparedStatement.executeUpdate();
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                order.setId(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Order> getAllOrdersForCustomer(int customerId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM order WHERE  customer_id=? ORDER BY order_date DESC";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, customerId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Order order = new Order();
                order.setId(resultSet.getInt("id"));
                order.setCustomerId(String.valueOf(resultSet.getInt("customer_id")));
                order.setOrderDate(resultSet.getTimestamp("order_date").toLocalDateTime());
                order.setTotalPrice(resultSet.getDouble("total_price"));
                order.setStatus(resultSet.getNString(" status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    public boolean canChangeStatus(OrderStatus current, OrderStatus next) {
        switch (current) {
            case PENDING:
                return next == OrderStatus.PREPARING;
            case PREPARING:
                return next == OrderStatus.READY;
            case READY:
                return next == OrderStatus.DELIVERED;
            default:
                return false;
        }

    }

    public List<Order> getAllOrders() {
        return null;
    }
}
    
