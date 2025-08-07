package setup.demo.service.impl;

import setup.demo.dto.*;
import setup.demo.entity.*;
import setup.demo.repository.LoadRepository;
import setup.demo.service.LoadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LoadServiceImpl implements LoadService {

    private final LoadRepository loadRepository;

    @Override
    public LoadResponseDTO createLoad(LoadRequestDTO dto) {
        Load load = Load.builder()
                .shipperId(dto.getShipperId())
                .facility(Facility.builder()
                        .loadingPoint(dto.getFacility().getLoadingPoint())
                        .unloadingPoint(dto.getFacility().getUnloadingPoint())
                        .loadingDate(dto.getFacility().getLoadingDate())
                        .unloadingDate(dto.getFacility().getUnloadingDate())
                        .build())
                .productType(dto.getProductType())
                .truckType(dto.getTruckType())
                .noOfTrucks(dto.getNoOfTrucks())
                .weight(dto.getWeight())
                .comment(dto.getComment())
                .datePosted(dto.getDatePosted())
                .status(LoadStatus.POSTED)
                .build();

        load = loadRepository.save(load);
        return mapToDTO(load);
    }

    @Override
    public LoadResponseDTO getLoad(UUID id) {
        Load load = loadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Load not found"));
        return mapToDTO(load);
    }

    @Override
    public List<LoadResponseDTO> getLoads(String shipperId, String truckType, String status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Load> loadPage = loadRepository.findAll(pageable);

        return loadPage.getContent().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoadResponseDTO updateLoad(UUID id, LoadRequestDTO dto) {
        Load load = loadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Load not found"));

        load.setShipperId(dto.getShipperId());
        load.setFacility(Facility.builder()
                .loadingPoint(dto.getFacility().getLoadingPoint())
                .unloadingPoint(dto.getFacility().getUnloadingPoint())
                .loadingDate(dto.getFacility().getLoadingDate())
                .unloadingDate(dto.getFacility().getUnloadingDate())
                .build());
        load.setProductType(dto.getProductType());
        load.setTruckType(dto.getTruckType());
        load.setNoOfTrucks(dto.getNoOfTrucks());
        load.setWeight(dto.getWeight());
        load.setComment(dto.getComment());
        load.setDatePosted(dto.getDatePosted());

        return mapToDTO(loadRepository.save(load));
    }

    @Override
    public void deleteLoad(UUID id) {
        if (!loadRepository.existsById(id)) {
            throw new RuntimeException("Load not found");
        }
        loadRepository.deleteById(id);
    }

    private LoadResponseDTO mapToDTO(Load load) {
        return LoadResponseDTO.builder()
                .id(load.getId())
                .shipperId(load.getShipperId())
                .facility(FacilityDTO.builder()
                        .loadingPoint(load.getFacility().getLoadingPoint())
                        .unloadingPoint(load.getFacility().getUnloadingPoint())
                        .loadingDate(load.getFacility().getLoadingDate())
                        .unloadingDate(load.getFacility().getUnloadingDate())
                        .build())
                .productType(load.getProductType())
                .truckType(load.getTruckType())
                .noOfTrucks(load.getNoOfTrucks())
                .weight(load.getWeight())
                .comment(load.getComment())
                .datePosted(load.getDatePosted())
                .status(load.getStatus())
                .build();
    }
}
