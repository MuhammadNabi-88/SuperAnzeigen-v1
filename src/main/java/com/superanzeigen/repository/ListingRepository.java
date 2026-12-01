package com.superanzeigen.repository;
import com.superanzeigen.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ListingRepository extends JpaRepository<Listing, Long> {

    // NO parameter - because True is already in the name
    List<Listing> findByActiveTrueOrderByFeaturedDescCreatedAtDesc();

    List<Listing> findByCategoryAndActiveTrue(String category);

    List<Listing> findByTitleContainingIgnoreCaseAndActiveTrue(String title);
}