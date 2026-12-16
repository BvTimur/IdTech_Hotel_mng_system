package com.example.Hotel_room_mng_Idtech.responseDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDetailsDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

}
