package com.cognizant.tbs.services.impl;

import com.cognizant.tbs.models.PassengerInfo;
import com.cognizant.tbs.models.TicketInfo;
import com.cognizant.tbs.repository.TicketRepository;
import com.cognizant.tbs.services.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public TicketInfo bookTicket(PassengerInfo passengerInfo) {
        return ticketRepository.bookTicket(passengerInfo);
    }

    @Override
    public List<TicketInfo> findAll() {
        return ticketRepository.findAll();
    }

    @Override
    public TicketInfo getTicketByPnr(String pnr) {
        return ticketRepository.getTicketByPnr(pnr);
    }

    @Override
    public TicketInfo updateTicket(String pnr, PassengerInfo passengerInfo) {
        return ticketRepository.updateTicket(pnr, passengerInfo);
    }

    @Override
    public TicketInfo updateTicketStatus(String pnr, PassengerInfo passengerInfo) {
        return ticketRepository.updateTicketStatus(pnr, passengerInfo);
    }

    @Override
    public String deleteTicketByPnr(String pnr) {
        return ticketRepository.deleteTicketByPnr(pnr);
    }
}
