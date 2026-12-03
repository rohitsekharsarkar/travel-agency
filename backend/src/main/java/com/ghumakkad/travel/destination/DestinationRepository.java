package com.ghumakkad.travel.destination;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinationRepository extends JpaRepository<Destination, Long> {

    Optional<Destination> findBySlug(String slug);

    boolean existsBySlug(String slug);

    List<Destination> findByFeaturedTrueOrderByNameAsc();

    Page<Destination> findByNameContainingIgnoreCaseOrRegionContainingIgnoreCase(
            String name, String region, Pageable pageable);
}
