package com.example.hotel.service;

import com.example.hotel.dto.RoomCreateRequest;
import com.example.hotel.dto.RoomDto;
import com.example.hotel.model.Room;
import com.example.hotel.model.RoomStatus;
import com.example.hotel.model.RoomType;
import com.example.hotel.repo.RoomRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RoomService {

    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public RoomDto create(RoomCreateRequest req) {
      if (repo.existsByNumber(req.number())) {
        throw new IllegalArgumentException("Room number exists");
      }
        Room r = new Room();
        r.setNumber(req.number());
        r.setType(req.type());
        r.setStatus(RoomStatus.AVAILABLE);
        repo.save(r);
        return toDto(r);
    }

    public List<RoomDto> all() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public RoomDto get(Long id) {
        return toDto(repo.findById(id).orElseThrow(() -> new RuntimeException("Room not found")));
    }

    public RoomDto update(Long id, RoomCreateRequest req) {
        Room r = repo.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));
        r.setNumber(req.number());
        r.setType(req.type());
        return toDto(r);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<RoomDto> available(RoomType type, LocalDate start, LocalDate end) {
        return repo.findAvailable(type, start, end).stream().map(this::toDto).toList();
    }

    private RoomDto toDto(Room r) {
        return new RoomDto(r.getId(), r.getNumber(), r.getType(), r.getStatus());
    }
}
