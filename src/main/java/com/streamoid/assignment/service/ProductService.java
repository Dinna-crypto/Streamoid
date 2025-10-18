package com.streamoid.assignment.service;

import com.streamoid.assignment.model.Product;
import com.streamoid.assignment.repository.ProductRepository;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public Page<Product> findProductsByFilters(String brand, String color, Double minPrice, Double maxPrice, Pageable pageable) {

        brand = (brand != null && !brand.trim().isEmpty()) ? brand.trim() : null;
        color = (color != null && !color.trim().isEmpty()) ? color.trim() : null;
        return productRepository.findByFilters(brand, color, minPrice, maxPrice, pageable);
    }

    public List<String> uploadAndSaveCSV(MultipartFile file) throws IOException, CsvValidationException {
        List<String> errors = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
             CSVReader csvReader = new CSVReader(reader)) {
             
            csvReader.readNext();

            String[] line;
            int rowNum = 1;
            while ((line = csvReader.readNext()) != null) {
                rowNum++;
                if (line.length < 8) {
                    errors.add("Invalid number of columns at row " + rowNum);
                    continue;
                }

                String sku = line[0].trim();
                String name = line[1].trim();
                String brand = line[2].trim();
                String color = line[3].trim();
                String size = line[4].trim();

                Double mrp, price;
                Integer quantity;

                try {
                    mrp = Double.parseDouble(line[5].trim());
                    price = Double.parseDouble(line[6].trim());
                    quantity = Integer.parseInt(line[7].trim());
                } catch (NumberFormatException e) {
                    errors.add("Invalid numeric value at row " + rowNum);
                    continue;
                }

                if (sku.isEmpty() || name.isEmpty() || brand.isEmpty()) {
                    errors.add("Missing required fields at row " + rowNum);
                    continue;
                }

                if (price > mrp) {
                    errors.add("Price greater than MRP at row " + rowNum);
                    continue;
                }

                if (quantity <= 0) {
                    errors.add("Quantity must be greater than zero at row " + rowNum);
                    continue;
                }

                Product product = new Product();
                product.setSku(sku);
                product.setName(name);
                product.setBrand(brand);
                product.setColor(color);
                product.setSize(size);
                product.setMrp(mrp);
                product.setPrice(price);
                product.setQuantity(quantity);


                productRepository.save(product);
            }
        }
        return errors;
    }
}
