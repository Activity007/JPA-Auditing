package co.istad.testing.controller;

import co.istad.testing.entity.Product;
import co.istad.testing.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductRepository repository;

    @PostMapping
    public Product create(@RequestBody Product product) {
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product update(
            @PathVariable Long id,
            @RequestBody Product request
    ) {
        Product product = repository.findById(id)
                .orElseThrow();

        product.setName(request.getName());
        product.setPrice(request.getPrice());

        return repository.save(product);
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow();
    }
    @GetMapping
    public List<Product>findAll(){
        return repository.findAll();
    }

}

