package org.example.aiservice.FeignLogic;

import lombok.Data;
import lombok.ToString;

@ToString
@Data
public class TestDto {

    private Integer id;
    private String name;
    private String description;
    private String category;
    private Integer useNumber;


}
