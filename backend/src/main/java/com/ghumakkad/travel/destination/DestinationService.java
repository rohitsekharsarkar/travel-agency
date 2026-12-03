package com.ghumakkad.travel.destination;

import com.ghumakkad.travel.common.DuplicateResourceException;
import com.ghumakkad.travel.common.PageResponse;
import com.ghumakkad.travel.common.ResourceNotFoundException;
import com.ghumakkad.travel.destination.dto.DestinationRequest;
import com.ghumakkad.travel.destination.dto.DestinationResponse;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DestinationService {

    private final DestinationRepository repository;

    public DestinationService(DestinationRepository repository) {
        this.repository = repository;
    }

    public PageResponse<DestinationResponse> search(String query, Pageable pageable) {
        Page<Destination> page = (query == null || query.isBlank())
                ? repository.findAll(pageable)
                : repository.findByNameContainingIgnoreCaseOrRegionContainingIgnoreCase(query.trim(), query.trim(), pageable);
        return PageResponse.from(page, DestinationResponse::from);
    }

    public List<DestinationResponse> featured() {
        return repository.findByFeaturedTrueOrderByNameAsc().stream().map(DestinationResponse::from).toList();
    }

    public DestinationResponse getBySlug(String slug) {
        return repository.findBySlug(slug)
                .map(DestinationResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("No destination found for '" + slug + "'"));
    }

    /**
     * For other modules, such as Booking. They call this instead of touching the
     * destinations table, so Destination can later become its own service.
     */
    public DestinationSummary getSummary(Long id) {
        return repository.findById(id)
                .map(DestinationSummary::from)
                .orElseThrow(() -> new ResourceNotFoundException("No destination with id " + id));
    }

    @Transactional
    public DestinationResponse create(DestinationRequest request) {
        String slug = resolveSlug(request);
        if (repository.existsBySlug(slug)) {
            throw new DuplicateResourceException("A destination with slug '" + slug + "' already exists");
        }
        Destination destination = new Destination();
        apply(destination, request, slug);
        return DestinationResponse.from(repository.save(destination));
    }

    @Transactional
    public DestinationResponse update(Long id, DestinationRequest request) {
        Destination destination = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No destination with id " + id));
        String slug = resolveSlug(request);
        if (!slug.equals(destination.getSlug()) && repository.existsBySlug(slug)) {
            throw new DuplicateResourceException("A destination with slug '" + slug + "' already exists");
        }
        apply(destination, request, slug);
        return DestinationResponse.from(destination);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("No destination with id " + id);
        }
        repository.deleteById(id);
    }

    private void apply(Destination d, DestinationRequest r, String slug) {
        d.setName(r.name().trim());
        d.setSlug(slug);
        d.setRegion(r.region().trim());
        d.setCountry(r.country() == null || r.country().isBlank() ? "India" : r.country().trim());
        d.setShortDescription(r.shortDescription().trim());
        d.setDescription(r.description());
        d.setBestTimeToVisit(r.bestTimeToVisit());
        d.setImageUrl(r.imageUrl());
        d.setFeatured(r.featured());
    }

    private String resolveSlug(DestinationRequest r) {
        return (r.slug() != null && !r.slug().isBlank()) ? r.slug() : slugify(r.name());
    }

    static String slugify(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return normalized.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
