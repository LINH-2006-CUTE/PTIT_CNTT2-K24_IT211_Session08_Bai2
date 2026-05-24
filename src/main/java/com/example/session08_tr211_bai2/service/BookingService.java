package com.example.session08_tr211_bai2.service;

import com.example.session08_tr211_bai2.model.entity.Ticket;
import com.example.session08_tr211_bai2.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BookingService {
    private final TicketRepository ticketRepository;

    @Transactional
    public void bookTicket(Long flightId, String passengerName) {
        Ticket ticket = new Ticket();
        ticket.setPassengerName(passengerName);
        ticket.setStatus("BOOKED");
        ticketRepository.save(ticket);
    }

    @Transactional
    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket khong tim thay"));
        ticket.setStatus("CANCELED");
        ticketRepository.save(ticket);
    }
}