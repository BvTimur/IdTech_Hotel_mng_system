package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.dateTimeFormatter.HotelDateTimeFormatter;
import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import com.example.Hotel_room_mng_Idtech.exception.BookingCancelException;
import com.example.Hotel_room_mng_Idtech.exception.BookingNotFoundException;
import com.example.Hotel_room_mng_Idtech.exception.CheckinException;
import com.example.Hotel_room_mng_Idtech.mapStruct.BookingMapstruct;
import com.example.Hotel_room_mng_Idtech.model.Booking;
import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.repository.BookingRepository;
import com.example.Hotel_room_mng_Idtech.requestDTO.BookingDTO;
import com.example.Hotel_room_mng_Idtech.responseDTO.CustomerDetailsDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapstruct bookingMapstruct;
    private final RoomService roomService;
    private final HotelDateTimeFormatter dateTimeFormatter;
    private final EmailService emailService;

    public BookingDTO save(Booking booking)
    {
        return bookingMapstruct.toDTO(bookingRepository.save(booking))   ;
    }

    public List<BookingDTO> findAll()
    {
        return bookingRepository.findAll()
                .stream()
                .map(bookingMapstruct::toDTO)
                .toList();
    }

    public BookingDTO findById(Long id)
    {
        return bookingRepository.findById(id)
                .map(bookingMapstruct::toDTO)
                .orElseThrow(()->new RuntimeException("Booking ID not found"));
    }

    @Transactional
    public BookingDTO bookRoom(BookingDTO bookingDTO)
    {

        /// get Booking object
        Booking booking = bookingMapstruct.toEntity(bookingDTO);///have no ID

        /// required for changing RoomStatus.

        Room room = roomService.getRoom(booking.getRoomId());
        room.setRoomStatus(RoomStatus.BOOKED);///Room has a booked status now.
        roomService.save(room);///TRANSACTION 1



        System.err.println("BookingDTO - " + bookingDTO.getFirstName());
        System.err.println("Booking After Mapstruct - "+ booking.getFirstName());




          sendMail(booking);
            return  save(booking);///TRANSACTION 2
    }



    public void sendMail(Booking booking){

        String to = booking.getEmail();
        String subject = "BOOKING RESULT.";
        String message = "you have successfully booked a room.\n " +
        bookingMapstruct.toDTO(booking).toString();

        emailService.sendEmail(to,subject,message);
    }
    public boolean existsById(Long id)
    {
        return bookingRepository.existsById(id);
    }

    @Transactional
    public BookingDTO cancelBooking(Long id)
    {

        if(existsById(id))
        {

            Booking booking =  bookingRepository.findById(id).get();
            BookingStatus bookingStatus1 = booking.getBookingStatus();

            if(bookingStatus1==BookingStatus.BOOKED)////Same Line       <<<<<<<<<<<<<<<<<<<<<<<<
            {
                booking.setBookingStatus(BookingStatus.CANCELLED);

                Room room = roomService.getRoom(findById(id).getRoomId());
                save(booking);///Transaction 1

                room.setRoomStatus(RoomStatus.AVAILABLE);
                roomService.save(room);///Transaction 2
                return bookingMapstruct.toDTO(booking);
            }
        }

        throw new BookingCancelException("Booking with ID "+id +" cannot be cancelled");
    }



    public CustomerDetailsDTO  checkInProcedure(Long id)
    {    ///
        if(existsById(id))
        {
            BookingDTO bookingDto = findById(id);

                setCheckInStatus(id);/// right approach, to clean code.

            return  CustomerDetailsDTO.builder()
                    .firstName(bookingDto.getFirstName())
                    .lastName(bookingDto.getLastName())
                    .email(bookingDto.getEmail())
                    .phoneNumber(bookingDto.getPhoneNumber())
                    .build();
        }
            throw new BookingNotFoundException("Booking with ID - " + id + "is not found.");

    }

    @Transactional
    private Booking setCheckInStatus(Long id)/// changes status for CHECKED_IN.   <<<<<<<<<<<< Built In method.
    {
        Booking booking = bookingRepository.findById(id).get();

        Room room = roomService.checkInToRoom(booking.getRoomId());
        room.setRoomStatus(RoomStatus.OCCUPIED);
        roomService.save(room);///transaction 1

        booking.setBookingStatus(BookingStatus.CHECKED_IN);
        return bookingRepository.save(booking);///transaction 2
    }


    /// /////////////////// FILTER SECTION///////////////////
    /// ALL COULD BE AVOIDED WITH ONE LAST FILTER METHOD//////
//    public List<Booking> filterByEmail( String email)
//    {
//
//        List<Booking> bookings = findAll().stream()
//                .filter(x->x.getEmail().equalsIgnoreCase(email))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Booking with email - " + email);
//        }
//        return bookings;
//    }
//
//
//    public List<Booking> filterByFirstName( String firstName)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->x.getFirstName().equalsIgnoreCase(firstName))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Booking with First Name - " + firstName);
//        }
//        return bookings;
//
//    }
//
//
//    public List<Booking> filterByLastName( String lastName)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->x.getLastName().equalsIgnoreCase(lastName))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Booking with Last Name - " + lastName);
//        }
//        return bookings;
//
//    }
//
//
//    public List<Booking> filterByRoomId(Long id)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->x.getRoomId().equals(id))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Booking with Room Id - " + id);
//        }
//        return bookings;
//
//    }
//
//
//
//    public List<Booking> filterByBookingStatus(BookingStatus bookingStatus)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->x.getBookingStatus().equals(bookingStatus))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Records with booking status - " + bookingStatus);
//        }
//        return bookings;
//
//    }
//
//
//
//    public List<Booking> filterByCheckInDate(String checkInDate)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->dateTimeFormatter.dateToString(x.getCheckInDate()).equals(checkInDate))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Bookings with check-in date - " + checkInDate );
//        }
//        return bookings;
//
//    }
//
//
//    public List<Booking> filterByCheckOutDate( String checkOutDate)
//    {
//        List<Booking> bookings = findAll().stream()
//                .filter(x->dateTimeFormatter.dateToString(x.getCheckOutDate()).equals(checkOutDate))
//                .toList();
//
//        if(bookings.isEmpty())
//        {
//            throw new BookingNotFoundException("No Bookings with check-in date - " + checkOutDate);
//        }
//        return bookings;
//
//    }
//

/// /////THIS METHOD DOES ALL THE FILTERING///////
    public List<BookingDTO> multipleFilters(
                                         String firstName,
                                         String lastName,
                                         String email,
                                         String phoneNumber,
                                         Long roomId,
                                         String checkInDate,
                                         String checkOutDate,
                                         BookingStatus bookingStatus)
    {
         return findAll().stream()
                .filter(x->firstName==null ||
                        x.getFirstName().equalsIgnoreCase(firstName))
                .filter(x->lastName==null ||
                        x.getLastName().equalsIgnoreCase(lastName))
                .filter(x-> email==null ||
                        x.getEmail().equalsIgnoreCase(email))
                .filter(x->phoneNumber==null ||
                        x.getPhoneNumber().equalsIgnoreCase(phoneNumber))
                .filter(x->roomId==null ||
                        x.getRoomId().equals(roomId))
                .filter(x->checkInDate==null ||
                        dateTimeFormatter.dateToString(x.getCheckInDate()).equalsIgnoreCase(checkInDate))
                .filter(x->checkOutDate==null ||
                        dateTimeFormatter.dateToString(x.getCheckOutDate()).equalsIgnoreCase(checkOutDate))
                .filter(x->bookingStatus==null ||
                        x.getBookingStatus().toString().equalsIgnoreCase(bookingStatus.toString()))
                .toList();



    }





}
