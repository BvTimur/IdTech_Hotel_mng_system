package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.exception.ItemReportNotFoundException;
import com.example.Hotel_room_mng_Idtech.mapStruct.ItemReportMapStruct;
import com.example.Hotel_room_mng_Idtech.model.ItemReport;
import com.example.Hotel_room_mng_Idtech.repository.ItemReportRepository;
import com.example.Hotel_room_mng_Idtech.requestDTO.ItemReportDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ItemReportService {

        private final ItemReportRepository itemReportRepository;
        private final ItemReportMapStruct itemReportMapStruct;

        public ItemReport save(ItemReport itemReport)
        {
            return itemReportRepository.save(itemReport);
        }


        public List<ItemReport> findAll()
        {

            return itemReportRepository.findAll();
        }


        public ItemReport findById( Long id)
        {
            if(existsById(id))
            {
                return itemReportRepository.findById(id)
                        .stream().findFirst().get();
            }

            throw new ItemReportNotFoundException("Item Report with ID - " + id + " not found.");
        }

        public boolean existsById(Long id)
        {
            return itemReportRepository.existsById(id);
        }

        /// /////////////////////FUNCTIONALITY/////////////


    public ItemReportDTO createReport(ItemReportDTO itemReportDTO)
    {
        ItemReport itemReport = itemReportMapStruct.toEntity(itemReportDTO);

        save(itemReport);
        return itemReportMapStruct.toDTO(itemReport);

    }


    public List<ItemReportDTO> getItemReportDTOList()
    {
        return findAll().stream().map(itemReportMapStruct::toDTO)
                .toList();



    }


    public ItemReportDTO mapToDTO(ItemReport itemReport)
    {


        return itemReportMapStruct.toDTO(itemReport);
    }


}
