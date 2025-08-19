package com.example.hotel;

import static org.junit.jupiter.api.Assertions.assertFalse;

import com.example.hotel.dto.RoomCreateRequest;
import com.example.hotel.model.RoomType;
import com.example.hotel.service.RoomService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class RoomAvailabilityTest {

    @Autowired
    RoomService roomService;

    @Test
    void createAndFindAvailable() {
        roomService.create(new RoomCreateRequest(101, RoomType.SINGLE));
        var list = roomService.available(RoomType.SINGLE, LocalDate.now().plusDays(1),
            LocalDate.now().plusDays(3));
        assertFalse(list.isEmpty());
    }
}
