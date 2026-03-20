package com.example.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "user")
@Getter
@Setter
public class User extends BaseClass{
    private String name;
    private String phone;

    @OneToMany(mappedBy = "user")
    private List<Ticket> tickets;
}
