package com.example.hotel.service;

import com.example.hotel.dto.BookingCreateRequest;
import com.example.hotel.dto.BookingDto;
import com.example.hotel.model.Booking;
import com.example.hotel.model.BookingStatus;
import com.example.hotel.model.Client;
import com.example.hotel.model.Room;
import com.example.hotel.repo.BookingRepository;
import com.example.hotel.repo.ClientRepository;
import com.example.hotel.repo.RoomRepository;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookingService {

    private final BookingRepository repo;
    private final ClientRepository clientRepo;
    private final RoomRepository roomRepo;

    public BookingService(BookingRepository repo, ClientRepository clientRepo,
        RoomRepository roomRepo) {
        this.repo = repo;
        this.clientRepo = clientRepo;
        this.roomRepo = roomRepo;
    }

    public BookingDto create(BookingCreateRequest req) {
        LocalDate start = LocalDate.parse(req.startDate()), end = LocalDate.parse(req.endDate());
      if (!start.isBefore(end)) {
        throw new IllegalArgumentException("startDate must be before endDate");
      }
        Room room = roomRepo.findById(req.roomId())
            .orElseThrow(() -> new RuntimeException("Room not found"));
        Client client = clientRepo.findById(req.clientId())
            .orElseThrow(() -> new RuntimeException("Client not found"));
      if (repo.hasOverlap(room.getId(), start, end)) {
        throw new IllegalStateException(
            "The room with id=" + room.getId() + " is already booked for the dates " + start
                + " to " + end);
      }
        Booking b = new Booking();
        b.setClient(client);
        b.setRoom(room);
        b.setStartDate(start);
        b.setEndDate(end);
        b.setStatus(BookingStatus.ACTIVE);
        repo.save(b);
        return toDto(b);
    }

    public List<BookingDto> all() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public BookingDto get(Long id) {
        return toDto(
            repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found")));
    }

    public BookingDto update(Long id, BookingCreateRequest req) {
        Booking b = repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        LocalDate start = LocalDate.parse(req.startDate()), end = LocalDate.parse(req.endDate());
      if (!start.isBefore(end)) {
        throw new IllegalArgumentException("startDate must be before endDate");
      }
      if (repo.hasOverlap(b.getRoom().getId(), start, end)) {
        throw new IllegalStateException(
            "The room with id=" + b.getRoom().getId() + " is already booked for the dates "
                + start + " to " + end);
      }
        b.setStartDate(start);
        b.setEndDate(end);
        return toDto(b);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<BookingDto> byRoom(Long roomId) {
        return repo.findByRoom_Id(roomId).stream().map(this::toDto).toList();
    }

    public BookingDto cancel(Long id) {
        Booking b = repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        LocalDate now = LocalDate.now(ZoneId.of("Europe/Zurich"));
      if (!now.isBefore(b.getStartDate().minusDays(1))) {
        throw new IllegalStateException("Cannot cancel later than 24h before arrival");
      }
        b.setStatus(BookingStatus.CANCELED);
        return toDto(b);
    }

    public BookingDto confirm(Long id) {
        Booking b = repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(BookingStatus.CONFIRMED);
        return toDto(b);
    }

    private BookingDto toDto(Booking b) {
        return new BookingDto(b.getId(), b.getClient().getId(), b.getRoom().getId(),
            b.getStartDate().toString(), b.getEndDate().toString(), b.getStatus());
    }
}
