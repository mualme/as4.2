package com.example.as4.model.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String name;
    private String cellNumber;
    private String type;
    private Double price;
    private Integer duration;
}