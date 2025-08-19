package com.example.hotel.repo;

import com.example.hotel.model.Booking;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByRoom_Id(Long roomId);

    @Query("""
          SELECT CASE WHEN COUNT(b)>0 THEN true ELSE false END FROM Booking b
          WHERE b.room.id = :roomId AND b.status <> 'CANCELED' AND
          NOT (b.endDate <= :start OR b.startDate >= :end)
        """)
    boolean hasOverlap(@Param("roomId") Long roomId, @Param("start") LocalDate start,
        @Param("end") LocalDate end);
}
