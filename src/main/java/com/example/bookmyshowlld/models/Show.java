package com.example.bookmyshowlld.models;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.Date;
import java.util.List;
@Entity(name = "show")
public class Show extends BaseClass{
    private Date startTime;
    private Date endTime;

    @OneToMany(mappedBy = "show")
    private List<ShowSeat> showSeats;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Audi audi;
}
