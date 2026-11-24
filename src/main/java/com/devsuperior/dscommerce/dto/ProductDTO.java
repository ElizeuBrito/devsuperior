package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.Product;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.*;

@JsonPropertyOrder({"id", "name", "description", "price", "imgUrl"})
public class ProductDTO {

    private Long id;

    @NotNull //Verifies if the name attribute is sent in the payload
    @NotEmpty //Verifies if the name attribute is empty, example: "name": ""
    @NotBlank(message = "Required field!") //Verifies if the name attribute contains blank spaces, example: "name": "  "
    @Size(min = 3, max = 80, message = "Name must be between 3 and 80 characters!")
    private String name;

    @NotBlank(message = "Required field!") //Verifies if the name attribute contains blank spaces, example: "description": "  "
    @Size(min = 10, message = "Description must have at least 10 characters!")
    private String description;

    @Positive(message = "Price must contain positive value!")
    private Double price;

    private String imgUrl;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String description, Double price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
    }

    public ProductDTO(Product entity) {
        id = entity.getId();
        name = entity.getName();
        description = entity.getDescription();
        price = entity.getPrice();
        imgUrl = entity.getImgUrl();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public String getImgUrl() {
        return imgUrl;
    }
}
