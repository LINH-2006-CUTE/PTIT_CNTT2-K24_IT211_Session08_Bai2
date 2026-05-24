package com.example.session08_tr211_bai2.controller;
import com.example.session08_tr211_bai2.model.dto.request.BookingRequest;
import com.example.session08_tr211_bai2.service.BookingService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@AllArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/book")
    public ResponseEntity<String> bookTicket(@Valid @RequestBody BookingRequest request) {
        bookingService.bookTicket(request.getFlightId(), request.getPassengerName());
        return ResponseEntity.ok("Đặt vé thành công!");
    }
    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<String> cancelTicket(@PathVariable Long ticketId) {
        bookingService.cancelTicket(ticketId);
        return ResponseEntity.ok("Hủy vé thành công!");
    }
}