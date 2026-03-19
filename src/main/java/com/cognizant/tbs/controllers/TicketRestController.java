package com.cognizant.tbs.controllers;

import com.cognizant.tbs.models.PassengerInfo;
import com.cognizant.tbs.models.TicketInfo;
import com.cognizant.tbs.services.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TicketRestController {
    private final TicketService ticketService;

    public TicketRestController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/ticket")
    public ResponseEntity<TicketInfo> bookTicket(@RequestBody PassengerInfo passenger) {
        TicketInfo ticketInfo = ticketService.bookTicket(passenger);
        return new ResponseEntity<>(ticketInfo, HttpStatus.CREATED);
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<TicketInfo>> getAllTickets() {
        List<TicketInfo> tickets = ticketService.findAll();
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/ticket/{pnr}")
    public ResponseEntity<?> getTicketByPnr(@PathVariable String pnr) {
        TicketInfo ticketInfo = ticketService.getTicketByPnr(pnr);
        if(ticketInfo == null) {
            return ResponseEntity.badRequest().body("No Ticket available with pnr: " + pnr);
        }
        return ResponseEntity.ok(ticketInfo);
    }

    @PutMapping("/ticket/{pnr}")
    public ResponseEntity<?>  updateTicket(@PathVariable String pnr, @RequestBody PassengerInfo passenger) {
        TicketInfo updatedTicketInfo = ticketService.updateTicket(pnr, passenger);
        if(updatedTicketInfo == null) {
            return ResponseEntity.badRequest().body("No Ticket available with pnr: " + pnr);
        }
        return ResponseEntity.ok(updatedTicketInfo);
    }

    @PatchMapping("/ticket/{pnr}")
    public ResponseEntity<?> updateTicketStatus(@PathVariable String pnr, @RequestBody  PassengerInfo passenger) {
        TicketInfo updatedTicketInfo = ticketService.updateTicketStatus(pnr, passenger);
        if(updatedTicketInfo == null) {
            return ResponseEntity.badRequest().body("No Ticket available with pnr: " + pnr);
        }
        return ResponseEntity.ok(updatedTicketInfo);
    }

    @DeleteMapping("/ticket/{pnr}")
    public ResponseEntity<String> deleteTicketByPnr(@PathVariable String pnr) {
        String result = ticketService.deleteTicketByPnr(pnr);
        if(result == null) {
            return ResponseEntity.badRequest().body("No Ticket available with pnr: " + pnr);
        }
        return ResponseEntity.ok(result);
    }
}
