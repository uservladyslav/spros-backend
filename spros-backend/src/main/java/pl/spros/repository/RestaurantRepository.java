package pl.spros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.spros.entity.Restaurant;

import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    Optional<Restaurant> findBySlugAndActiveTrue(String slug);
}
