package org.example.springbootgeneral;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.ResourceUrlProvider;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ResourceUrlProvider resourceUrlProvider;
    List<Product> products;

    public ProductController(ResourceUrlProvider resourceUrlProvider) {
        this.products = new ArrayList<>();
        products.add(Product.builder().id(1L).name("Buscapina Duo").description("Fiebre").codeBar("72365344").price(3500.05).build());
        products.add(Product.builder().id(2L).name("Tafirol").description("Tos/Fiebre").codeBar("72365333").price(3500.05).build());
        this.resourceUrlProvider = resourceUrlProvider;
    }


    @GetMapping("")
    public ResponseEntity<List<Product>> getAllProducts(@RequestParam String pageSize) {
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        return ResponseEntity.ok(product);
    }

    @PostMapping("")
    public ResponseEntity<Void> saveProduct(@RequestBody Product product) {
        products.add(product);

        return ResponseEntity.created(URI.create("/api/v1/products/" + product.getId().toString())).build();
    }

    @PutMapping("")
    public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
        // Codigo para update en RestController
        Optional<Product> productSelected = products.stream()
                .filter(p -> p.getId().equals(product.getId()))
                .findFirst();

        if (productSelected.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product result = productSelected.get();
        result.setDescription(product.getDescription());
        result.setName(product.getName());
        result.setCodeBar(product.getCodeBar());
        result.setPrice(product.getPrice());

        return ResponseEntity.ok(result);
    }
}
