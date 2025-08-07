package setup.demo.controller;

import setup.demo.dto.BookingRequestDTO;
import setup.demo.dto.BookingResponseDTO;
import setup.demo.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public BookingResponseDTO createBooking(@RequestBody @Valid BookingRequestDTO dto) {
        return bookingService.createBooking(dto);
    }

    @GetMapping("/{bookingId}")
    public BookingResponseDTO getBooking(@PathVariable UUID bookingId) {
        return bookingService.getBooking(bookingId);
    }

    @GetMapping
    public List<BookingResponseDTO> getBookings(
            @RequestParam(required = false) UUID loadId,
            @RequestParam(required = false) String transporterId,
            @RequestParam(required = false) String status) {
        return bookingService.getBookings(loadId, transporterId, status);
    }

    @PutMapping("/{bookingId}")
    public BookingResponseDTO updateBooking(@PathVariable UUID bookingId,
                                            @RequestBody @Valid BookingRequestDTO dto) {
        return bookingService.updateBooking(bookingId, dto);
    }

    @DeleteMapping("/{bookingId}")
    public void deleteBooking(@PathVariable UUID bookingId) {
        bookingService.deleteBooking(bookingId);
    }
}
