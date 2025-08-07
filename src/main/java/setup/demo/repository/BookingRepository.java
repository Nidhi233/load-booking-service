package setup.demo.repository;

import setup.demo.entity.Booking;
import setup.demo.entity.BookingStatus;
import setup.demo.entity.Load;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findByLoadAndStatus(Load load, BookingStatus status);
    List<Booking> findByLoadIdAndTransporterIdAndStatus(UUID loadId, String transporterId, BookingStatus status);
    List<Booking> findByLoadId(UUID loadId);
}
