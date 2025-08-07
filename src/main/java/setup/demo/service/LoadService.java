package setup.demo.service;

import setup.demo.dto.LoadRequestDTO;
import setup.demo.dto.LoadResponseDTO;

import java.util.List;
import java.util.UUID;

public interface LoadService {
    LoadResponseDTO createLoad(LoadRequestDTO requestDTO);
    LoadResponseDTO getLoad(UUID id);
    List<LoadResponseDTO> getLoads(String shipperId, String truckType, String status, int page, int size);
    LoadResponseDTO updateLoad(UUID id, LoadRequestDTO requestDTO);
    void deleteLoad(UUID id);
}
