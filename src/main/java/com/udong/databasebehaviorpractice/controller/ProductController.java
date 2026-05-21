package com.udong.databasebehaviorpractice.controller;

import com.udong.databasebehaviorpractice.entities.Product;
import com.udong.databasebehaviorpractice.mapper.ProductMapper;
import com.udong.databasebehaviorpractice.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @PostMapping("test-same-object-after-save-then-find")
    public ResponseEntity<Product> createProduct(
            @RequestBody ProductDto productDto
    ) {
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepository.save(product);

        Product findProduct = productRepository.findById(savedProduct.getId()).orElse(null);
        log.info("notSavedProduct: {}", product);
        log.info("savedProduct: {}", savedProduct);
        log.info("findProduct: {}", findProduct);
        return ResponseEntity.ok(savedProduct);

        /**
         * log output:
         * SO we can conclude that product entity is same when in same transaction
         * : notSavedProduct: com.udong.jpa-behavior-practice.entities.Product@509bcf19
         * : savedProduct: com.udong.jpa-behavior-practice.entities.Product@509bcf19
         * : findProduct: com.udong.jpa-behavior-practice.entities.Product@509bcf19
         */
    }

    @PostMapping("/test-dirty-checking")
    public ResponseEntity<Product> testDirtyChecking(@RequestBody ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);

        // This call completes a transaction immediately
        Product savedProduct = productRepository.save(product);

        // Even if you change this now, it WON'T be updated in DB automatically
        // because this method is not @Transactional
        // so this is not dirty object
        savedProduct.setName("Changed After Save");

        return ResponseEntity.ok(savedProduct);
    }

    @Transactional // <- Dirty checking works here
    @PostMapping("/test-transactional-dirty-checking")
    public ResponseEntity<Product> testTransactional(@RequestBody ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepository.save(product);

        // This WILL be saved to DB automatically when the method ends
        // so this is consider dirty object
        savedProduct.setName("Changed Because Transactional");

        return ResponseEntity.ok(savedProduct);
    }
}
