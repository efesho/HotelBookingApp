package com.example.hotel.repo;

import com.example.hotel.model.Room;
import com.example.hotel.model.RoomType;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoomRepository extends JpaRepository<Room, Long> {

    boolean existsByNumber(Integer number);

    @Query("""
          SELECT r FROM Room r WHERE r.status = 'AVAILABLE' AND r.type = :type AND
          r.id NOT IN (
            SELECT b.room.id FROM Booking b
            WHERE NOT (b.endDate <= :start OR b.startDate >= :end) AND b.status <> 'CANCELED'
          )
        """)
    List<Room> findAvailable(@Param("type") RoomType type, @Param("start") LocalDate start,
        @Param("end") LocalDate end);
}
