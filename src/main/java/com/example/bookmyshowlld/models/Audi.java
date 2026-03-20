package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "audi")
@Setter
@Getter
public class Audi extends BaseClass{

    private String name;
    private int capacity;

    @OneToMany(mappedBy = "audi")
    private List<Show> shows;

    @OneToMany(mappedBy = "audi")
    private List<Seat> seats;

    @ManyToOne
    private Theatre theatre;
}
