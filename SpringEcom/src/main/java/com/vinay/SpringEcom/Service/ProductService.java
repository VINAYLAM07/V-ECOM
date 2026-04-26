package com.vinay.SpringEcom.Service;

import com.vinay.SpringEcom.Model.Product;
import com.vinay.SpringEcom.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProducts() {
       return  productRepo.findAll();
    }

    public Product getProductById(int id) {
        return productRepo.findById(id).orElse(new Product(-1));
    }

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        Product existing;
        if (product.getId() != null) {
            // Update existing
            existing = productRepo.findById(product.getId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            // Copy only non-null fields from incoming product
            if (product.getName() != null) existing.setName(product.getName());
            if (product.getPrice() != null) existing.setPrice(product.getPrice());
            if (product.getDescription() != null) existing.setDescription(product.getDescription());
            if (product.getCategory() != null) existing.setCategory(product.getCategory());
            if (product.getBrand() != null) existing.setBrand(product.getBrand());
            if (product.getStockQuantity() != 0) existing.setStockQuantity(product.getStockQuantity());
            if (product.getReleaseDate() != null) existing.setReleaseDate(product.getReleaseDate());
            if (product.getProductAvailable() != null) existing.setProductAvailable(product.getProductAvailable());
        } else {
            // New product → save as is
            existing = product;
        }

        // Handle image if present
        if (image != null && !image.isEmpty()) {
            existing.setImageData(image.getBytes());
            existing.setImageType(image.getContentType());
            existing.setImageName(image.getOriginalFilename());
        }

        return productRepo.save(existing);
    }


//    // For creating a brand new product
//    public Product addNewProduct(Product product, MultipartFile image) throws IOException {
//        if (image != null && !image.isEmpty()) {
//            product.setImageData(image.getBytes());
//            product.setImageType(image.getContentType());
//            product.setImageName(image.getOriginalFilename());
//        }
//        return productRepo.save(product);
//    }
//
//    public Product addAndUpdateProduct(Product product, MultipartFile image) throws IOException {
//        Product existing = productRepo.findById(product.getId()).orElseThrow(() -> new RuntimeException("Product not found"));
//
//        if (product.getName() != null) {
//            existing.setName(product.getName());
//        }
//        if (product.getPrice() != null) { // careful, primitive double/int default to 0
//            existing.setPrice(product.getPrice());
//        }
//        if (product.getDescription() != null) {
//            existing.setDescription(product.getDescription());
//        }
//        if (product.getCategory() != null) {
//            existing.setCategory(product.getCategory());
//        }
//        if (product.getBrand() != null) {
//            existing.setBrand(product.getBrand());
//        }
//        if (product.getProductAvailable() != null) {
//            existing.setProductAvailable(product.getProductAvailable());
//        }
//        if (product.getStockQuantity() != 0) {
//            existing.setStockQuantity(product.getStockQuantity());
//        }
//        if (product.getReleaseDate() != null) {
//            existing.setReleaseDate(product.getReleaseDate());
//        }
//
//        if (image != null && !image.isEmpty()) {
//            existing.setImageData(image.getBytes());
//            existing.setImageType(image.getContentType());
//            existing.setImageName(image.getOriginalFilename());
//        }
//
//        return productRepo.save(existing);
//    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return  productRepo.searchProducts(keyword);
    }


    public void saveProduct(Product product) {
        productRepo.save(product);
    }
}
