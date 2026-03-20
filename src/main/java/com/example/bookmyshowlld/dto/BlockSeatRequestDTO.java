package com.example.bookmyshowlld.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Data
public class BlockSeatRequestDTO {
    private Long showId;
    private List<Long> showSeats;
    private Long userId;

    public List<Long> getSeatIds() {
        return showSeats;
    }
}
