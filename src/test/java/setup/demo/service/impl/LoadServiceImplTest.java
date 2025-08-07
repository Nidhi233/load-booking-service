package setup.demo.service.impl;

import setup.demo.dto.*;
import setup.demo.entity.*;
import setup.demo.repository.LoadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoadServiceImplTest {

    @Mock
    private LoadRepository loadRepository;

    @InjectMocks
    private LoadServiceImpl loadService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createLoad_shouldReturnSavedLoad() {
        LoadRequestDTO request = LoadRequestDTO.builder()
                .shipperId("S1")
                .facility(FacilityDTO.builder()
                        .loadingPoint("Pune")
                        .unloadingPoint("Delhi")
                        .loadingDate(LocalDateTime.now())
                        .unloadingDate(LocalDateTime.now().plusDays(1))
                        .build())
                .productType("Fruits")
                .truckType("Small")
                .noOfTrucks(2)
                .weight(500.0)
                .comment("Urgent")
                .datePosted(LocalDateTime.now())
                .build();

        Load load = Load.builder()
                .id(UUID.randomUUID())
                .shipperId("S1")
                .facility(new Facility("Pune", "Delhi", LocalDateTime.now(), LocalDateTime.now().plusDays(1)))
                .productType("Fruits")
                .truckType("Small")
                .noOfTrucks(2)
                .weight(500.0)
                .comment("Urgent")
                .datePosted(LocalDateTime.now())
                .status(LoadStatus.POSTED)
                .build();

        when(loadRepository.save(any())).thenReturn(load);

        LoadResponseDTO response = loadService.createLoad(request);

        assertEquals("S1", response.getShipperId());
        verify(loadRepository, times(1)).save(any());
    }

    @Test
    void getLoad_shouldThrowIfNotFound() {
        UUID id = UUID.randomUUID();
        when(loadRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> loadService.getLoad(id));
    }
}
