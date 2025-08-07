package setup.demo.service.impl;

import setup.demo.dto.BookingRequestDTO;
import setup.demo.dto.BookingResponseDTO;
import setup.demo.entity.*;
import setup.demo.repository.BookingRepository;
import setup.demo.repository.LoadRepository;
import setup.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final LoadRepository loadRepository;

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {
        Load load = loadRepository.findById(dto.getLoadId())
                .orElseThrow(() -> new RuntimeException("Load not found"));

        if (load.getStatus() == LoadStatus.CANCELLED) {
            throw new RuntimeException("Cannot book a cancelled load");
        }

        Booking booking = Booking.builder()
                .load(load)
                .transporterId(dto.getTransporterId())
                .proposedRate(dto.getProposedRate())
                .comment(dto.getComment())
                .status(BookingStatus.PENDING)
                .requestedAt(dto.getRequestedAt())
                .build();

        Booking saved = bookingRepository.save(booking);

        // Mark load as BOOKED
        load.setStatus(LoadStatus.BOOKED);
        loadRepository.save(load);

        return mapToDTO(saved);
    }

    @Override
    public BookingResponseDTO getBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToDTO(booking);
    }

    @Override
    public List<BookingResponseDTO> getBookings(UUID loadId, String transporterId, String status) {
        List<Booking> results;

        if (loadId != null && transporterId != null && status != null) {
            results = bookingRepository.findByLoadIdAndTransporterIdAndStatus(
                    loadId, transporterId, BookingStatus.valueOf(status));
        } else if (loadId != null) {
            results = bookingRepository.findByLoadId(loadId);
        } else {
            results = bookingRepository.findAll();
        }

        return results.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public BookingResponseDTO updateBooking(UUID bookingId, BookingRequestDTO dto) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setTransporterId(dto.getTransporterId());
        booking.setProposedRate(dto.getProposedRate());
        booking.setComment(dto.getComment());
        booking.setRequestedAt(dto.getRequestedAt());

        return mapToDTO(bookingRepository.save(booking));
    }

    @Override
    public void deleteBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Load load = booking.getLoad();
        bookingRepository.deleteById(bookingId);

        // Handle load status transitions
        List<Booking> remaining = bookingRepository.findByLoadId(load.getId());

        boolean allRejectedOrDeleted = remaining.isEmpty() ||
                remaining.stream().allMatch(b -> b.getStatus() == BookingStatus.REJECTED);

        if (allRejectedOrDeleted) {
            load.setStatus(LoadStatus.POSTED);
        } else {
            load.setStatus(LoadStatus.BOOKED);
        }

        loadRepository.save(load);
    }

    private BookingResponseDTO mapToDTO(Booking b) {
        return BookingResponseDTO.builder()
                .id(b.getId())
                .loadId(b.getLoad().getId())
                .transporterId(b.getTransporterId())
                .proposedRate(b.getProposedRate())
                .comment(b.getComment())
                .status(b.getStatus())
                .requestedAt(b.getRequestedAt())
                .build();
    }
}
