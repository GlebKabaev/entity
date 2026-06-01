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
public class AircraftSeatId implements Serializable {

    @Column(name = "aircraft_code", length = 3, columnDefinition = "bpchar", nullable = false)
    private String aircraftCode;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;
}