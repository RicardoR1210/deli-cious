package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private Order order;
    private LocalDateTime dateTime;

    public Receipt(Order order) {
        this.order = order;
        this.dateTime = LocalDateTime.now();
    }

    public Order getOrder() {
        return order;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public String generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        receipt.append("===== DELI-cious =====\n");
        receipt.append(dtf.format(dateTime));
        receipt.append("\n");
        for (MenuItem item : order.getItems()) {
            receipt.append(item.getName());
            receipt.append("-$");
            receipt.append(item.getPrice());
            receipt.append("\n");

            receipt.append(item.toString()).append("\n");
        }
        receipt.append("Total: $").append(order.getTotalPrice());
        return receipt.toString();
    }
    public String getFileName(){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String formattedDate = dtf.format(dateTime);
        return formattedDate +".txt";
    }
}
