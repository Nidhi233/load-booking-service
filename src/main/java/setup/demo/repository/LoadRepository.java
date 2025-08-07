package setup.demo.repository;

import setup.demo.entity.Load;
import setup.demo.entity.LoadStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LoadRepository extends JpaRepository<Load, UUID> {
    List<Load> findByShipperIdAndTruckTypeAndStatus(String shipperId, String truckType, LoadStatus status);
}
