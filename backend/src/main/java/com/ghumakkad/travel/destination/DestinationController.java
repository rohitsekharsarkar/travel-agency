package com.ghumakkad.travel.destination;

import com.ghumakkad.travel.common.PageResponse;
import com.ghumakkad.travel.destination.dto.DestinationRequest;
import com.ghumakkad.travel.destination.dto.DestinationResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/destinations")
public class DestinationController {

    private final DestinationService service;

    public DestinationController(DestinationService service) {
        this.service = service;
    }

    @GetMapping
    public PageResponse<DestinationResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        int safeSize = Math.min(Math.max(size, 1), 50);
        return service.search(q, PageRequest.of(Math.max(page, 0), safeSize, Sort.by("name")));
    }

    @GetMapping("/featured")
    public List<DestinationResponse> featured() {
        return service.featured();
    }

    @GetMapping("/{slug}")
    public DestinationResponse getBySlug(@PathVariable String slug) {
        return service.getBySlug(slug);
    }

    // TODO (Phase 2): restrict create/update/delete to ADMIN with Spring Security + JWT.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DestinationResponse create(@Valid @RequestBody DestinationRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public DestinationResponse update(@PathVariable Long id, @Valid @RequestBody DestinationRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
