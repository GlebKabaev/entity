package a.home.bookings.entity.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketFlightId implements Serializable {

    @Column(name = "ticket_no", length = 13, columnDefinition = "bpchar", nullable = false)
    private String ticketNo;

    @Column(name = "flight_id", nullable = false)
    private Integer flightId;
}