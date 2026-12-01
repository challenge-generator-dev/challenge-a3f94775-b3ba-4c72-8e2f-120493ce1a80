// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.Product;
import domain.ProductRequest;
import infrastructure.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product createProduct(ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    public Product getProductById(Long id) {
      throw new UnsupportedOperationException("TODO(reto): getProductById");
    }
}