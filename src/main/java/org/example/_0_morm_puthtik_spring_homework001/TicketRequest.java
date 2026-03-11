package org.example._0_morm_puthtik_spring_homework001;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TicketRequest {
    private String passengerName;
    private String travelDate;
    private String sourceStation;
    private String destinationStation;
    private double price;
    private String paymentStatus;
    private String ticketStatus;
    private int seatNumber;
}
