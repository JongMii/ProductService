package io.github.productservice.productservice.application;

import io.github.productservice.productservice.application.response.productsResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
    @RequestMapping("/api/v1/products")
    @RequiredArgsConstructor
    public class ProductController {

        private final ProductService productService;

        @GetMapping("/{product_id}")
        @ResponseStatus(HttpStatus.OK)
        public productsResponse getProductDetail(@Valid @PathVariable int product_id) {
            return productService.getProductDetail(product_id);
        }
}
