package pl.spros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.spros.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
