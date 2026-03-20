package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;


import java.util.List;

@Entity(name = "theatre")
@Getter
@Setter
public class Theatre extends BaseClass{
    private String name;
    private String address;

    @OneToMany(mappedBy = "theatre")
    private List<Audi> audis;

    @ManyToOne
    private City city;
}
