package com.example.Hotel_room_mng_Idtech.model;

import com.example.Hotel_room_mng_Idtech.enums.ItemStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="item_reports")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ItemReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="room_id")
    private Long roomId;
    private String name;
    private String description;
    @JsonFormat(pattern = "dd-MMM-yyyy")
    private LocalDate   date;

    private String foundBy;

    @Enumerated(EnumType.STRING)
    private ItemStatus itemStatus;
}
