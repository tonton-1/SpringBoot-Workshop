package com.example.crudproductapi.service;

import com.example.crudproductapi.entity.Product;
import com.example.crudproductapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }



    public Product saveProduct(Product product){
      return productRepository.save(product);
    }

    public List<Product> findAllProducts(){
        return productRepository.findAll();
    }

   public Product findProductsById(Integer id){
     return productRepository.findById(id)
              .orElseThrow(() -> new RuntimeException("ไม่พบ id "+id));
   }

    public String deleteProductsById(Integer Id) {
      if (productRepository.existsById(Id)){
          productRepository.deleteById(Id);
          return "ลบเรียบร้อย";
      }else {
          return "ไม่พบข้อมูล";
      }

    }

    public Product updateProduct(Product product){
        if (productRepository.existsById(product.getId())){
            return  productRepository.save(product);
        }else {
            throw  new RuntimeException("ไม่พบข้อมูล");
        }


    }





}
