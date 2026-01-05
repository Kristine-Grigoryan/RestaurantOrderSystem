package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private int id;
    private String customerId;
    private LocalDateTime orderDate;
    private double totalPrice;
    private String status;


}