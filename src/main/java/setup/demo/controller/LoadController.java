package setup.demo.controller;

import setup.demo.dto.LoadRequestDTO;
import setup.demo.dto.LoadResponseDTO;
import setup.demo.service.LoadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/load")
@RequiredArgsConstructor
public class LoadController {

    private final LoadService loadService;

    @PostMapping
    public LoadResponseDTO createLoad(@RequestBody @Valid LoadRequestDTO dto) {
        return loadService.createLoad(dto);
    }

    @GetMapping("/{loadId}")
    public LoadResponseDTO getLoad(@PathVariable UUID loadId) {
        return loadService.getLoad(loadId);
    }

    @GetMapping
    public List<LoadResponseDTO> getLoads(
            @RequestParam(required = false) String shipperId,
            @RequestParam(required = false) String truckType,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return loadService.getLoads(shipperId, truckType, status, page, size);
    }

    @PutMapping("/{loadId}")
    public LoadResponseDTO updateLoad(@PathVariable UUID loadId,
                                      @RequestBody @Valid LoadRequestDTO dto) {
        return loadService.updateLoad(loadId, dto);
    }

    @DeleteMapping("/{loadId}")
    public void deleteLoad(@PathVariable UUID loadId) {
        loadService.deleteLoad(loadId);
    }
}
