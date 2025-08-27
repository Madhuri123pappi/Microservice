package com.example.product_services.Controller;

import com.example.product_services.Dto.ProductRequest;
import com.example.product_services.Dto.ProductResponse;
import com.example.product_services.Repository.productRepository;
import com.example.product_services.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public String CreateProduct(@RequestBody ProductRequest productRequest)
    {
        productService.createProduct(productRequest);
        return "Product added successfully";
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getProducts()
    {
        List<ProductResponse> productResponseList=productService.getProducts();
        return productResponseList;
    }



}
