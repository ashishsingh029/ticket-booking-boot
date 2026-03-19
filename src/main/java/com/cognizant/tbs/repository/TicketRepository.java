package com.cognizant.tbs.repository;

import com.cognizant.tbs.models.PassengerInfo;
import com.cognizant.tbs.models.TicketInfo;
import com.cognizant.tbs.utils.TicketUtils;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TicketRepository {
    private final TicketUtils ticketUtils;
    private List<TicketInfo> tickets;

    public TicketRepository() {
        ticketUtils = new TicketUtils();
        this.tickets = new ArrayList<>();
    }

    public TicketInfo bookTicket(PassengerInfo passengerInfo) {
        String pnr = ticketUtils.generatePNR();
        String ticketStatus = ticketUtils.generateStatus();
        double fare = ticketUtils.generateFare();

        TicketInfo ticketInfo = new TicketInfo(pnr, passengerInfo.getName(), passengerInfo.getFrom(), passengerInfo.getTo(), passengerInfo.getTrainNumber(), ticketStatus, passengerInfo.getDob(), passengerInfo.getJourneyDate(), fare);
        tickets.add(ticketInfo);
        return ticketInfo;
    }

    public List<TicketInfo> findAll() {
        return tickets;
    }

    public TicketInfo getTicketByPnr(String pnr) {
        return tickets.stream()
                .filter(ticket -> ticket.getPnr().equals(pnr))
                .findFirst().orElse(null);
    }

    public TicketInfo updateTicket(String pnr, PassengerInfo passengerInfo) {
        TicketInfo modifiedTicketInfo = tickets.stream()
                .filter(ticket -> ticket.getPnr().equals(pnr))
                .findFirst().orElse(null);
        if(modifiedTicketInfo == null) {
            return null;
        }
        modifiedTicketInfo.setName(passengerInfo.getName());
        modifiedTicketInfo.setFrom(passengerInfo.getFrom());
        modifiedTicketInfo.setTo(passengerInfo.getTo());
        modifiedTicketInfo.setDob(passengerInfo.getDob());
        modifiedTicketInfo.setJourneyDate(passengerInfo.getJourneyDate());
        modifiedTicketInfo.setTrainNumber(passengerInfo.getTrainNumber());
        tickets = tickets.stream()
                .map(ticket -> ticket.getPnr().equals(pnr) ? modifiedTicketInfo : ticket)
                .collect(Collectors.toList());
        return modifiedTicketInfo;
    }

    public TicketInfo updateTicketStatus(String pnr, PassengerInfo passengerInfo) {
        TicketInfo modifiedTicketInfo = tickets.stream()
                .filter(ticket -> ticket.getPnr().equals(pnr))
                .findFirst().orElse(null);
        if(modifiedTicketInfo == null) {
            return null;
        }
        String newStatus = modifiedTicketInfo.getStatus().equals("CNF") ? "WL" : "CNF";
        modifiedTicketInfo.setStatus(newStatus);
        tickets = tickets.stream()
                .map(ticket -> ticket.getPnr().equals(pnr) ? modifiedTicketInfo : ticket)
                .collect(Collectors.toList());
        return modifiedTicketInfo;
    }

    public String deleteTicketByPnr(String pnr) {
        boolean pnrExists = tickets.stream()
                .anyMatch(ticket -> ticket.getPnr().equals(pnr));
        if(!pnrExists) {
            return null;
        }
        tickets = tickets.stream()
                .filter(ticket -> !ticket.getPnr().equals(pnr))
                .collect(Collectors.toList());
        return "Ticket with pnr " + pnr + " deleted successfully";
    }
}
