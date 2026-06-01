package a.home.bookings.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Data
@Table(
        name = "aircrafts",
        schema = "bookings",
        check = @CheckConstraint(name = "aircraft_range_check", constraint = "range > 0")
)
@NoArgsConstructor
public class Aircraft {

    @Id
    @Column(name = "aircraft_code", length = 3, columnDefinition = "bpchar", nullable = false)
    private String aircraftCode;

    @Column(name = "model", columnDefinition = "text", nullable = false)
    private String model;

    @Column(name = "range", nullable = false)
    private Integer range;

    @OneToMany(mappedBy = "aircraft")
    private List<Flight> flights;

    @OneToMany(mappedBy = "aircraft")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<Seat> seats;

}
