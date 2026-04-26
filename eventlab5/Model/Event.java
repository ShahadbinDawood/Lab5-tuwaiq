package com.example.eventlab5.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Event {
    private String ID ;
    private String description ;
    private int capacity;
    @JsonFormat( pattern = "yyyy-MM-dd")
    private Date startDate;
    @JsonFormat( pattern = "yyyy-MM-dd")
    private Date endDate;

}
