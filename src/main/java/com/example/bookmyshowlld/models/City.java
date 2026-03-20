package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "city")
@Getter
@Setter
public class City extends BaseClass{

    private String name;
    private String address;

    @OneToMany(mappedBy = "city")
    private List<Theatre> theatres;
}
