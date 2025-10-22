package com.adem.marques.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarqueDto {
    private Long id;
    private String vetCode;
    private String marqueName;
    private String description;
    private String vetName;
}