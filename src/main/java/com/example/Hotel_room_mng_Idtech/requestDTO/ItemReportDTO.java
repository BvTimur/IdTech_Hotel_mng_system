package com.example.Hotel_room_mng_Idtech.requestDTO;

import com.example.Hotel_room_mng_Idtech.enums.ItemStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemReportDTO {

    private String name;
    private String description;
    private Long roomId;
    @JsonFormat(pattern = "dd-MMM-yyyy")
    private LocalDate date;

    private String foundBy;

    private ItemStatus itemStatus;
}


