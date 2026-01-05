package service;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DBConnectionProvider;
import model.Customer;
import model.Dish;
import model.DishCategory;
import model.Order;

import java.util.Scanner;

public class RestaurantOrder implements Commands {

    private static Scanner scanner = new Scanner(System.in);
    private static CustomerService customerService = new CustomerService();
    private static DishService dishService = new DishService();
    private static OrderService orderService = new OrderService();
    private static OrderItemService orderItemService = new OrderItemService();
    private static Connection connection = DBConnectionProvider.getInstance().getConnection();

    public static void main(String[] args) {
        boolean isRun = true;
        while (isRun) {
            Commands.printCommands();
            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    isRun = false;
                    break;
                case ADD_UPDATE_DELETE_DISHES:
                    System.out.println("Please  enter Dish Name");
                    break;
                case ADD_SHOW_CUSTOMERS:
                    System.out.println("Please enter Customer ID for the order  ");
                    int customerId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Creating order for Customer" + customerId);
                    break;
                case GREAT_NEW_ORDER:
                    System.out.println("Please enter new order");
                    break;
                case ADD_DISHES_TO_ORDER:
                    printaAllDishes();
                    break;
                case SHOW_ALL_ORDERS:
                    printAllOrders();
                    System.out.println("Please  show all orders ");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    break;
                case SHOW_CUSTUMER_ORDER_HISTORY:
                    printaAllCustomers();
                    break;
                case SHOW_ORDER_DETAILS:
                    System.out.println("Enter orderID");
                    int orderID = Integer.parseInt(scanner.nextLine());
                    showOrderDetails(orderID);
                    break;
                case CHANGE_ORDER_STATUS:
                    System.out.println("Please change order status");
                    break;
                case CALCULATE_ORDER_TOTAL_PRICE:
                    System.out.println("Calculating total");
                    break;
                case SHOW_MENU_BY_CATEGORY:
                    System.out.println("Please show restaurant menu");
                    break;
                default:
                    System.out.println("Invalid command");
            }


        }


    }

    private static void showOrderDetails(int orderID) {
        String sql = "SELECT * FROM order WHERE  customer_id=? , order_date,total_price,status";
       try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        preparedStatement.setInt(1, orderID);
        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {
            Order order = new Order();
            resultSet.getInt("id");
            order.setCustomerId(String.valueOf(resultSet.getInt("customer_id")));
            resultSet.getTimestamp("order_date").toLocalDateTime();
            resultSet.getDouble("total_price");
            resultSet.getNString(" status");
        }
    } catch(SQLException e){
            e.printStackTrace();


}
    }
    private static void printAllOrders() {
        System.out.println("Orderes");
        List<Order> orderes = orderService.getAllOrders();
        for (Order order : orderes) {
            System.out.println(order);
        }

    }

    private static void printaAllDishes() {
        System.out.println("Dishes");
        List<Dish> dishes = dishService.getAllDishes();
        for (Dish dish : dishes) {
            System.out.println(dish);
        }
    }


private static void printaAllCustomers() {
    List<Customer>allCustomers= customerService.getAllCustomers();
    for (Customer customer:allCustomers) {
        System.out.println(customer);
    }






        }

}
