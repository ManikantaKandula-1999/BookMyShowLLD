package com.example.bookmyshowlld.services;

import com.example.bookmyshowlld.dto.BlockSeatRequestDTO;
import com.example.bookmyshowlld.models.*;
import com.example.bookmyshowlld.repositories.ShowRepository;
import com.example.bookmyshowlld.repositories.ShowSeatRepository;
import com.example.bookmyshowlld.repositories.TicketRepository;
import com.example.bookmyshowlld.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService{

    private final CacheService cacheService;
    private final ShowSeatRepository showSeatRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final ShowRepository showRepository;

    public BookingServiceImpl(CacheService cacheService, ShowSeatRepository showSeatRepository, UserRepository userRepository, TicketRepository ticketRepository, ShowRepository showRepository) {
        this.cacheService = cacheService;
        this.showSeatRepository = showSeatRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.showRepository = showRepository;
    }

    @Override
    public boolean blockShowSeats(BlockSeatRequestDTO blockSeatRequestDTO){
        cacheService.getAllKeysAndValues();

        List<ShowSeat> showSeats = showSeatRepository.findAllByShowIdAndSeatIdIn(blockSeatRequestDTO.getShowId(), blockSeatRequestDTO.getSeatIds());

        for(ShowSeat showSeat : showSeats){
            if(showSeat.getStatus().equals(ShowSeatStatus.BOOKED)){
                return false;
            }
        }

        for(ShowSeat showSeat : showSeats){
            String status = (String) cacheService.get("seatId-"+ showSeat.getId() + "-userId" + blockSeatRequestDTO.getUserId());
            if(status !=null){
                return false;
            }
        }

        for(ShowSeat showSeat : showSeats){
            cacheService.set("seatId-"+ showSeat.getId() + "-userId" + blockSeatRequestDTO.getUserId(), "true");
        }

        cacheService.getAllKeysAndValues();

        return true;
    }

    @Override
    public Optional<Ticket> bookTicket(BlockSeatRequestDTO blockSeatRequestDTO){
        List<Long> seatIds = blockSeatRequestDTO.getSeatIds();

        for(Long seatId : seatIds){
           String status =  (String)cacheService.get("seatId-"+ seatId + "-userId" + blockSeatRequestDTO.getUserId());
           if(status == null){
               return Optional.empty();
           }
        }

        Show show = showRepository.findById(blockSeatRequestDTO.getShowId()).get();
        User user = userRepository.findById(blockSeatRequestDTO.getUserId()).get();
       Ticket ticket = createTicket(show, user, seatIds);
        return Optional.of(ticket);
    }

    private Ticket createTicket(Show show, User user, List<Long> seatIds){
        Ticket ticket = new Ticket();
        ticket.setShow(show);
        ticket.setUser(user);
        ticket.setTicketStatus(TicketStatus.BOOKED);
        ticketRepository.save(ticket);
        showSeatRepository.bookShowSeatsBulk(seatIds, ticket);
        return ticket;
    }

    @Override
    public void clearAllBlockedSeats(){
        cacheService.deleteAllKeys();
    }
}
