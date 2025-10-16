package edu.icet.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Order {
    private Integer orderId;
    private Date orderDate;
    private Double totalAmount;
    private Integer customerId;
    private Integer pharmacistId;
    private String  status;
}
