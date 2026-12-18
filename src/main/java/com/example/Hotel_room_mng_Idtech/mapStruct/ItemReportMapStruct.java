package com.example.Hotel_room_mng_Idtech.mapStruct;

import com.example.Hotel_room_mng_Idtech.model.ItemReport;
import com.example.Hotel_room_mng_Idtech.requestDTO.ItemReportDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemReportMapStruct {

    ItemReportDTO toDTO(ItemReport itemReport);

    ItemReport toEntity(ItemReportDTO itemReportDTO);
}
