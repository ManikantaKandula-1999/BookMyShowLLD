package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Entity(name = "ticket")
@Getter
@Setter
public class Ticket extends BaseClass{
    private String ticketNumber;
    private double amount;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "ticket")
    private List<ShowSeat> showSeats;

    @ManyToOne
    private Show show;

    private TicketStatus ticketStatus;

}
