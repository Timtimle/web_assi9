package vn.edu.hcmute.week14.vd3.repository;

import vn.edu.hcmute.week14.vd3.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.*;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select p from Product p where lower(p.name) like lower(concat(\'%\',:q,\'%\'))")
    Page<Product> searchAll(@Param("q")
    String q, Pageable page);

    @Query("select p from Product p where p.owner.id=:uid and lower(p.name) like lower(concat(\'%\',:q,\'%\'))")
    Page<Product> searchOwner(@Param("uid")
    Long uid, @Param("q")
    String q, Pageable page);

    long countByOwnerId(Long uid);
}
