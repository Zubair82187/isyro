package isyro_backend.repository;

import isyro_backend.entity.CustomerQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Repository
public interface CutomerQueryRepository extends JpaRepository<CustomerQuery, Long> {
    Page<CustomerQuery> findAllByProduct_Business_Id(Long businessId, Pageable pageable);
}
