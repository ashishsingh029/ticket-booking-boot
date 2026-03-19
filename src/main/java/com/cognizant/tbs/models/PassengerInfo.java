package com.cognizant.tbs.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PassengerInfo {
    private String name;
    private String from;
    private String to;
    private String dob;
    private String journeyDate;
    private String trainNumber;
}
