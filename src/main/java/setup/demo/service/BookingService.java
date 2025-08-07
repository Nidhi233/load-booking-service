package setup.demo.service;

import setup.demo.dto.BookingRequestDTO;
import setup.demo.dto.BookingResponseDTO;

import java.util.List;
import java.util.UUID;

public interface BookingService {
    BookingResponseDTO createBooking(BookingRequestDTO dto);
    BookingResponseDTO getBooking(UUID bookingId);
    List<BookingResponseDTO> getBookings(UUID loadId, String transporterId, String status);
    BookingResponseDTO updateBooking(UUID bookingId, BookingRequestDTO dto);
    void deleteBooking(UUID bookingId);
}
