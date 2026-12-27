package pl.spros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.spros.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}