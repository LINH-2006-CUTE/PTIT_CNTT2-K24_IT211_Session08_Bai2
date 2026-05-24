package com.example.session08_tr211_bai2.aspect;

import com.example.session08_tr211_bai2.model.entity.Ticket;
import com.example.session08_tr211_bai2.repository.FlightRepository;
import com.example.session08_tr211_bai2.repository.TicketRepository;
import lombok.AllArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@AllArgsConstructor
public class BusinessRuleAspect {
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @Before("execution(* com.example.session08_tr211_bai2.service.BookingService.cancelTicket(Long)) && args(ticketId)")
    public void validateCancellation(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        LocalDateTime limitTime = LocalDateTime.now().plusHours(24);
        boolean isEligible = flightRepository.existsByIdAndDepartureTimeAfter(ticket.getFlightId(), limitTime);

        if (!isEligible) {
            throw new RuntimeException("Không được hủy vé trong vòng 24 giờ trước khi bay!");
        }
    }
}