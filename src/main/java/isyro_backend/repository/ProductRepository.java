package isyro_backend.repository;

import isyro_backend.entity.Product;
import isyro_backend.enums.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategoriesContaining(String category);
    List<Product> findByCollectionContaining(String collection);
    List<Product> findByCollectionContaining(String collection, Sort sort);
    List<Product> findByAvailability(Availability availability);
}
