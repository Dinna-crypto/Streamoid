package com.streamoid.assignment.repository;

import com.streamoid.assignment.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import org.springframework.data.repository.query.Param;


@Repository

public interface ProductRepository extends JpaRepository<Product, String> {
    @Query("SELECT p FROM Product p WHERE " +
        "(:brand IS NULL OR LOWER(p.brand) = LOWER(:brand)) AND " +
        "(:color IS NULL OR LOWER(p.color) = LOWER(:color)) AND " +
        "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
        "(:maxPrice IS NULL OR p.price <= :maxPrice)")
    Page<Product> findByFilters(@Param("brand") String brand,
                                @Param("color") String color,
                                @Param("minPrice") Double minPrice,
                                @Param("maxPrice") Double maxPrice,
                                Pageable pageable);



    Page<Product> findByBrand(String brand, Pageable pageable);

    Page<Product> findByColor(String color, Pageable pageable);

    Page<Product> findByPriceBetween(Double min, Double max, Pageable pageable);

    Page<Product> findByBrandAndColor(String brand, String color, Pageable pageable);

    Page<Product> findByBrandAndPriceBetween(String brand, Double min, Double max, Pageable pageable);

    Page<Product> findByColorAndPriceBetween(String color, Double min, Double max, Pageable pageable);

    Page<Product> findByBrandAndColorAndPriceBetween(String brand, String color, Double min, Double max, Pageable pageable);

    @SuppressWarnings("null")
    Page<Product> findAll( Pageable pageable);

    @Query("SELECT DISTINCT p.brand FROM Product p")
    List<String> findAllBrands();

    @Query("SELECT DISTINCT p.color FROM Product p WHERE p.color IS NOT NULL")
    List<String> findAllColors();
}
