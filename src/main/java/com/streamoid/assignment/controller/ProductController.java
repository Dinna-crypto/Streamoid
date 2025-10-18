
package com.streamoid.assignment.controller;

import com.streamoid.assignment.model.Product;
import com.streamoid.assignment.repository.ProductRepository;
import com.streamoid.assignment.service.ProductService;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.*;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/")
    public String indexPage(Model model,
                            @RequestParam(value = "brand", required = false) String brand,
                            @RequestParam(value = "color", required = false) String color,
                            @RequestParam(value = "minPrice", required = false) Double minPrice,
                            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
                            @RequestParam(value = "page", defaultValue = "0") int page,
                            @RequestParam(value = "size", defaultValue = "10") int size) {

        PageRequest pageable = PageRequest.of(page, size);
        Page<Product> productPage = productService.findProductsByFilters(brand, color, minPrice, maxPrice, pageable);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("brands", productRepository.findAllBrands());
        model.addAttribute("colors", productRepository.findAllColors());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());

        model.addAttribute("brand", brand);
        model.addAttribute("color", color);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        return "index";
    }

 
    @PostMapping("/upload")
    public String handleCsvUpload(@RequestParam("file") MultipartFile file,
                                  RedirectAttributes redirectAttributes) throws IOException, CsvValidationException {
        List<String> errors = productService.uploadAndSaveCSV(file);
        if (!errors.isEmpty()) {
            redirectAttributes.addFlashAttribute("errors", errors);
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "File uploaded and processed successfully");
        }
        return "redirect:/";
    }



    @PostMapping("/api/products/upload")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> uploadCsvApi(@RequestParam("file") MultipartFile file)
            throws IOException, CsvValidationException {
        List<String> errors = productService.uploadAndSaveCSV(file);
        Map<String, Object> response = new HashMap<>();
        response.put("stored", errors.isEmpty() ? "All records saved successfully" : "Partial save (some errors)");
        response.put("failed", errors);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/products")
    @ResponseBody
    public ResponseEntity<List<Product>> listProducts() {
        List<Product> result = productRepository.findAll();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/products/search")
    @ResponseBody
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(value = "brand", required = false) String brand,
            @RequestParam(value = "color", required = false) String color,
            @RequestParam(value = "minPrice", required = false) Double minPrice,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice) {

        Page<Product> page = productService.findProductsByFilters(brand, color, minPrice, maxPrice, PageRequest.of(0, 50));
        return ResponseEntity.ok(page.getContent());
    }
}

