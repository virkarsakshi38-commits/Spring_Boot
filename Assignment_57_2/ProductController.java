
package com.marvellous.product;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController
{
    // GET Application
    @GetMapping
    public List<String> getProducts()
    {
        return Arrays.asList("Laptop", "Mobile");
    }

    // POST Application
    @PostMapping
    public ResponseEntity<String> createProduct()
    {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Product created");
    }

    // PUT Application
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id)
    {
        return "Product updated with id: " + id;
    }

    // DELETE Application
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id)
    {
        return "Product deleted with id: " + id;
    }
}

