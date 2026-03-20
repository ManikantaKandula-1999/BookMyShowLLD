package com.example.bookmyshowlld.services;

import com.example.bookmyshowlld.dto.BlockSeatRequestDTO;
import com.example.bookmyshowlld.models.ShowSeat;
import com.example.bookmyshowlld.models.Ticket;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface BookingService {

    boolean blockShowSeats(BlockSeatRequestDTO blockSeatRequestDTO);

    Optional<Ticket> bookTicket(BlockSeatRequestDTO blockSeatRequestDTO);

    void clearAllBlockedSeats();
}
