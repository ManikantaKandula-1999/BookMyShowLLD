package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "movie")
@Getter
@Setter
public class Movie extends BaseClass{
    private String name;
    private String poster;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows;
}
