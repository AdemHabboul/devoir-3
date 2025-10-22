package com.adem.marques.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VetementDto {
    private Long id;
    private String vetName;
    private String vetCode;
}
