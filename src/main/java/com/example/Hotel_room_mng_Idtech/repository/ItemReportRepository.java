package com.example.Hotel_room_mng_Idtech.repository;

import com.example.Hotel_room_mng_Idtech.model.ItemReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemReportRepository extends JpaRepository<ItemReport, Long> {
}
