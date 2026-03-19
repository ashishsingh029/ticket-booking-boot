package com.cognizant.tbs.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketInfo {
    private String pnr;
    private String name;
    private String from;
    private String to;
    private String trainNumber;
    private String status;
    private String dob;
    private String journeyDate;
    private double fare;
}
