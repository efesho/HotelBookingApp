package com.example.hotel.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*;
import java.time.LocalDate;
@Entity @Table(name="bookings") @Getter @Setter @NoArgsConstructor
public class Booking {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne(optional=false) @JoinColumn(name="client_id") private Client client;
  @ManyToOne(optional=false) @JoinColumn(name="room_id") private Room room;
  @NotNull private LocalDate startDate; @NotNull private LocalDate endDate;
  @Enumerated(EnumType.STRING) private BookingStatus status = BookingStatus.ACTIVE;
}
