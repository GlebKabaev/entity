package a.home.bookings.entity;
import a.home.bookings.entity.id.TicketFlightId;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "boarding_passes",
        schema = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"flight_id", "boarding_no"}),
                @UniqueConstraint(columnNames = {"flight_id", "seat_no"})
        }
)
@Data
public class BoardingPass {

    @EmbeddedId
    private TicketFlightId id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumns({
            @JoinColumn(name = "ticket_no", referencedColumnName = "ticket_no", columnDefinition = "bpchar"),
            @JoinColumn(name = "flight_id", referencedColumnName = "flight_id")
    })
    private TicketFlight ticketFlight;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;
}