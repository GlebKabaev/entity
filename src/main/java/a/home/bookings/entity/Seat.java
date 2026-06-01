package a.home.bookings.entity;

import a.home.bookings.entity.id.AircraftSeatId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "seats", schema = "bookings",check = {
        @CheckConstraint(constraint = "fare_conditions IN ('Economy', 'Comfort', 'Business')")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Seat {

    @EmbeddedId
    private AircraftSeatId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("aircraftCode")
    @JoinColumn(name = "aircraft_code", referencedColumnName = "aircraft_code", columnDefinition = "bpchar")
    private Aircraft aircraft;

    @Column(name = "fare_conditions", length = 10, nullable = false)
    private String fareConditions;
}