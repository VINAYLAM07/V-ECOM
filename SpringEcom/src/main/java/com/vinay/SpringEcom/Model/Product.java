
package com.vinay.SpringEcom.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "product")
@ToString(exclude = "imageData")
public class Product {
    public Product(int id){
        this.id = id;
    }
    public Product() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String brand;
    private String category;
    private String description;
    private String name;
    private BigDecimal price;
    @Column(name = "image_name")
    private String ImageName;
    @Column(name = "image_type")
    private String ImageType;

    public String getImageName() {
        return ImageName;
    }

    public void setImageName(String imageName) {
        ImageName = imageName;
    }

    public String getImageType() {
        return ImageType;
    }

    public void setImageType(String imageType) {
        ImageType = imageType;
    }

    public byte[] getImageData() {
        return imageData;
    }

    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }

    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    @Lob
    private byte[] imageData;
    @Column(name = "product_available")
    private Boolean productAvailable;
    @Column(name = "release_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.TIMESTAMP) // 👈 important for mapping datetime
    private Date releaseDate;
    @Column(name = "stock_quantity")
    private Integer stockQuantity;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public Boolean getProductAvailable() {
        return productAvailable;
    }
    public void setProductAvailable(Boolean productAvailable) {
        this.productAvailable = productAvailable;
    }
    public Date getReleaseDate() {
        return releaseDate;
    }
    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
    public Integer getStockQuantity() {
        return stockQuantity;
    }
    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
/*
package com.vinay.SpringEcom.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "product")
@Data // includes @Getter, @Setter, @RequiredArgsConstructor, @ToString, and @EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder // gives you a builder pattern for easy object creation
public class Product {

    public Product(int id) {
        this.id = id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String brand;
    private String category;
    private String description;
    private String name;
    private BigDecimal price;

    @Column(name = "image_name")
    private String imageName;

    @Column(name = "image_type")
    private String imageType;

    @Lob
    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    private byte[] imageData;

    @Column(name = "product_available")
    private Boolean productAvailable;

    @Column(name = "release_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.TIMESTAMP)
    private Date releaseDate;

    @Column(name = "stock_quantity")
    private Integer stockQuantity;
}


 */
