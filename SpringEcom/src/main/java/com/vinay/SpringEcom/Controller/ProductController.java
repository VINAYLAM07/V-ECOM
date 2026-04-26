package com.vinay.SpringEcom.Controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vinay.SpringEcom.Model.Product;
import com.vinay.SpringEcom.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ProductController {


    @Autowired
    private ProductService service;
//    @GetMapping("/products")
//    public List<Product> getProducts(){
//        return service.getAllProducts();
//    }

    @GetMapping("/products")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<List<Product>> getProducts() throws JsonProcessingException {
        List<Product> products = service.getAllProducts();
        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(products));
        return new ResponseEntity<>(products, HttpStatus.ACCEPTED);
    }

    @GetMapping("/products/{id}")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<Product> getProductById(@PathVariable int id) throws JsonProcessingException {
        Product products = service.getProductById(id);
        if (products.getId() > 0) {
            return new ResponseEntity<>(products, HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping("/products")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {
        Product savedProduct = null;
        try {
            savedProduct = service.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //    @CrossOrigin(origins = "http://localhost:5173")
//    @GetMapping("/products/{productId}/image")
//    public ResponseEntity<byte[]> getImage(@PathVariable int productId){
//        Product product =  service.getProductById(productId);
//        String mimeType = product.getImageType() != null ? product.getImageType() : "application/octet-stream";
//        if(product.getId()> 0){
//            return  ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(product.getImageData());
//        }else{
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//
//    }
    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/products/{productId}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int productId) {
        Product product = service.getProductById(productId);

        if (product != null && product.getId() > 0 && product.getImageData() != null) {
            // Use the image type if available, else default to a generic binary type
            String mimeType = product.getImageType();
            MediaType mediaType;
            try {
                mediaType = (mimeType != null && !mimeType.isEmpty())
                        ? MediaType.valueOf(mimeType)
                        : MediaType.APPLICATION_OCTET_STREAM;
            } catch (IllegalArgumentException e) {
                // fallback in case the stored mimeType is invalid
                mediaType = MediaType.APPLICATION_OCTET_STREAM;
            }

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .body(product.getImageData());
        } else {
            // Return 404 if no product found or no image available
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/products/{id}")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart(required = false) MultipartFile imageFile) throws IOException {
        Product updatedProduct = null;
        try {
            product.setId(id);
            updatedProduct = service.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PutMapping("/products/{id}/reduce-stock")
    @CrossOrigin(origins = "http://localhost:5173",   methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
    public ResponseEntity<String> reduceStock(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product == null || product.getId() < 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        if (product.getStockQuantity() > 0) {
            product.setStockQuantity(product.getStockQuantity() - 1);
            service.saveProduct(product);
            return new ResponseEntity<>("Stock reduced by 1", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Stock is already zero", HttpStatus.BAD_REQUEST);

        }
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Successfully deleted", HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>("Deteting product failed", HttpStatus.NO_CONTENT);
        }

    }

    @GetMapping("/products/search")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<List<Product>> searchFor(@RequestParam String name) {
        List<Product> products = service.searchProduct(name);
        System.out.println("Searching for Keyword: " + name);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }


}
