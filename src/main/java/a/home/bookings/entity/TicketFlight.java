package a.home.bookings.entity;

import a.home.bookings.entity.id.TicketFlightId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(
        name = "ticket_flights",
        schema = "bookings",
        check = {
                @CheckConstraint(constraint = "amount >= 0"),
                @CheckConstraint(constraint = "fare_conditions IN ('Economy', 'Comfort', 'Business')")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketFlight {
    @EmbeddedId
    private TicketFlightId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ticketNo")
    @JoinColumn(name = "ticket_no", referencedColumnName = "ticket_no", columnDefinition = "bpchar")
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("flightId")
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @Column(name = "fare_conditions", length = 10, nullable = false)
    private String fareConditions;

    @Column(name = "amount", precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @OneToOne(mappedBy = "ticketFlight")
    private BoardingPass boardingPass;
}