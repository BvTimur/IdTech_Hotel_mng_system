package com.example.Hotel_room_mng_Idtech.controller;


import com.example.Hotel_room_mng_Idtech.enums.ItemStatus;
import com.example.Hotel_room_mng_Idtech.model.ItemReport;
import com.example.Hotel_room_mng_Idtech.requestDTO.ItemReportDTO;
import com.example.Hotel_room_mng_Idtech.service.ItemReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lost-and-found")
@RequiredArgsConstructor
public class ItemReportController {

    private final ItemReportService itemReportService;


    @PostMapping
    public ItemReportDTO createItemReport(@RequestBody ItemReportDTO itemReportDTO)
    {
        return itemReportService.createReport(itemReportDTO);
    }

    @GetMapping("/{id}")
    public ItemReport getById(@PathVariable Long id)
    {
        return itemReportService.findById(id);

    }


    @GetMapping
    public List<ItemReportDTO> getItemReportList()
    {
        return itemReportService.getItemReportDTOList();

    }

    @PatchMapping("/{id}/status")
    public ItemReportDTO updateItemReportStatus(@PathVariable Long id,
                                                @RequestBody ItemStatus itemStatus
                                                )/// works in Body section, JSON - only STATUS value in "brackets"
    {
        ItemReport itemReport = itemReportService.findById(id);

        itemReport.setItemStatus(itemStatus);
        itemReportService.save(itemReport);


        return itemReportService.mapToDTO(itemReport);

    }

}
