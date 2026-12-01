// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.Product;
import domain.ProductRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }
}