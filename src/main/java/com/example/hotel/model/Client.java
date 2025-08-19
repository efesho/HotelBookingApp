package com.example.hotel.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*;
@Entity @Table(name="clients") @Getter @Setter @NoArgsConstructor
public class Client {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank private String firstName;
  @NotBlank private String lastName;
  @Email @Column(unique=true, nullable=false) private String email;
  @Pattern(regexp="^\\+?[0-9\\- ]{7,20}$") private String phone;
  @Column(nullable=false) private String passwordHash;
}
