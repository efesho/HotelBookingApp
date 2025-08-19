package com.example.hotel.service;

import com.example.hotel.dto.ClientCreateRequest;
import com.example.hotel.dto.ClientDto;
import com.example.hotel.model.Client;
import com.example.hotel.repo.ClientRepository;
import java.util.List;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClientService {

    private final ClientRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public ClientDto create(ClientCreateRequest req) {
      if (repo.findByEmail(req.email()).isPresent()) {
        throw new IllegalArgumentException("Email already exists");
      }
        Client c = new Client();
        c.setFirstName(req.firstName());
        c.setLastName(req.lastName());
        c.setEmail(req.email());
        c.setPhone(req.phone());
        c.setPasswordHash(encoder.encode(req.password()));
        repo.save(c);
        return toDto(c);
    }

    public List<ClientDto> all() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public ClientDto get(Long id) {
        return toDto(repo.findById(id).orElseThrow(() -> new RuntimeException("Client not found")));
    }

    public ClientDto update(Long id, ClientCreateRequest req) {
        Client c = repo.findById(id).orElseThrow(() -> new RuntimeException("Client not found"));
        c.setFirstName(req.firstName());
        c.setLastName(req.lastName());
        c.setPhone(req.phone());
        if (!c.getEmail().equals(req.email())) {
          if (repo.findByEmail(req.email()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
          }
            c.setEmail(req.email());
        }
      if (req.password() != null && !req.password().isBlank()) {
        c.setPasswordHash(encoder.encode(req.password()));
      }
        return toDto(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    private ClientDto toDto(Client c) {
        return new ClientDto(c.getId(), c.getFirstName(), c.getLastName(), c.getEmail(),
            c.getPhone());
    }
}
