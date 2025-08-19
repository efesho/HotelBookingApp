package com.example.hotel;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.hotel.dto.BookingCreateRequest;
import com.example.hotel.dto.ClientCreateRequest;
import com.example.hotel.dto.RoomCreateRequest;
import com.example.hotel.model.RoomType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class BookingApiTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    Long clientId;
    Long roomId;

    @BeforeEach
    void setup() throws Exception {
        var client = new ClientCreateRequest("Ivan", "Ivanov", "ivan@example.com", "+1234567890",
            "secret123");
        var cRes = mvc.perform(post("/api/clients").with(httpBasic("admin", "adminpass"))
                .contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(client)))
            .andExpect(status().isCreated()).andReturn();
        clientId = om.readTree(cRes.getResponse().getContentAsString()).get("id").asLong();
        var room = new RoomCreateRequest(201, RoomType.DOUBLE);
        var rRes = mvc.perform(post("/api/rooms").with(httpBasic("admin", "adminpass"))
                .contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(room)))
            .andExpect(status().isCreated()).andReturn();
        roomId = om.readTree(rRes.getResponse().getContentAsString()).get("id").asLong();
    }

    @Test
    void createBookingThenConflictOnOverlap() throws Exception {
        var b1 = new BookingCreateRequest(clientId, roomId, "2030-10-01", "2030-10-05");
        mvc.perform(post("/api/bookings").with(httpBasic("user", "userpass"))
                .contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(b1)))
            .andExpect(status().isCreated());
        var overlap = new BookingCreateRequest(clientId, roomId, "2030-10-03", "2030-10-06");
        mvc.perform(post("/api/bookings").with(httpBasic("user", "userpass"))
                .contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(overlap)))
            .andExpect(status().isConflict());
    }
}
