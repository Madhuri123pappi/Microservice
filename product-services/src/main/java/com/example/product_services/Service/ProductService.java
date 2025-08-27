package com.example.product_services.Service;

import com.example.product_services.Dto.ProductRequest;
import com.example.product_services.Dto.ProductResponse;
import com.example.product_services.Model.Product;
import com.example.product_services.Repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    productRepository productrepository;

    public void createProduct(ProductRequest productRequest) {
        Product product=new Product();
        product.setName(productRequest.name);
        product.setDescription(productRequest.description);
        product.setPrice(productRequest.price);

        productrepository.save(product);
    }

    public List<ProductResponse> getProducts()
    {
        List<Product> products=productrepository.findAll();
        List<ProductResponse> productResponseList=products.stream().map(x->MapperToObject(x)).toList();
        return productResponseList;
    }

    private ProductResponse MapperToObject(Product product)
    {
        ProductResponse ps=new ProductResponse();
        ps.setId(product.getId());
        ps.setName(product.getName());
        ps.setDescription(product.getDescription());
        ps.setPrice(product.getPrice());
        return ps;
    }



}
