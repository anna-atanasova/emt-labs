package com.example.labs.repository;

import com.example.labs.model.Accommodation;
import com.example.labs.model.Category;
import com.example.labs.projection.AccommodationBriefProjection;
import com.example.labs.projection.AccommodationExtendedProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccommodationRepo extends JpaRepository<Accommodation, Long>, JpaSpecificationExecutor<Accommodation> {

    @EntityGraph("accommodation.withHostAndCountry")
    Optional<Accommodation> findWithHostAndCountryById(Long id);

    List<AccommodationBriefProjection> findAllProjectedBy();

    List<AccommodationExtendedProjection> findAllExtendedProjectedBy();

    Page<Accommodation> findAllByCategory(Category category, Pageable pageable);

    Page<Accommodation> findAllByHostId(Long hostId, Pageable pageable);

    Page<Accommodation> findAllByHostCountryId(Long countryId, Pageable pageable);

    Page<Accommodation> findAllByNumRooms(Integer numRooms, Pageable pageable);

    Page<Accommodation> findAllByRentedFalse(Pageable pageable);
}
