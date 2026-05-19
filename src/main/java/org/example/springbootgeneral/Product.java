package org.example.springbootgeneral;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Product {

    private Long id;
    private String name;
    private String description;
    private String codeBar;
    private Double price;

}
