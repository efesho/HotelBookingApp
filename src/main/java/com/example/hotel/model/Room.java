package com.example.hotel.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*;
@Entity @Table(name="rooms", uniqueConstraints=@UniqueConstraint(columnNames="number"))
@Getter @Setter @NoArgsConstructor
public class Room {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotNull private Integer number;
  @Enumerated(EnumType.STRING) private RoomType type;
  @Enumerated(EnumType.STRING) private RoomStatus status = RoomStatus.AVAILABLE;
}
