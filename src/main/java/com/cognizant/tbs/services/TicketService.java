package com.cognizant.tbs.services;


import com.cognizant.tbs.models.PassengerInfo;
import com.cognizant.tbs.models.TicketInfo;

import java.util.List;

public interface TicketService {
    TicketInfo bookTicket(PassengerInfo passengerInfo);
    List<TicketInfo> findAll();
    TicketInfo getTicketByPnr(String pnr);
    TicketInfo updateTicket(String pnr, PassengerInfo passengerInfo);
    TicketInfo updateTicketStatus(String pnr, PassengerInfo passengerInfo);
    String deleteTicketByPnr(String pnr);
}
